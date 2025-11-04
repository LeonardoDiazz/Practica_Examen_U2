import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class JobBatchSimulator {

    private final ArrayQueue<Job> queue = new ArrayQueue<>();
    private final ArrayStack<Job> stack = new ArrayStack<>();
    private final SinglyLinkedList<Job> bitacora = new SinglyLinkedList<>();

    private static int parsePositiveInt(String token) {
        try {
            int n = Integer.parseInt(token);
            return n < 0 ? -1 : n;
        } catch (Exception e) {
            return -1;
        }
    }

    private void cmdAdd(String[] parts) {
        if (parts.length < 2 || parts[1].trim().isEmpty()) {
            System.out.println("ERROR: Falta ID de trabajo en ADD.");
            return;
        }
        String id = parts[1].trim();
        queue.enqueue(new Job(id));
    }

    private void cmdProcess(String[] parts) {
        if (parts.length < 2) {
            System.out.println("ERROR: PROCESS requiere un número.");
            return;
        }
        int n = parsePositiveInt(parts[1]);
        if (n <= 0) {
            System.out.println("ERROR: Número inválido para PROCESS.");
            return;
        }
        int k = Math.min(n, queue.size());
        for (int i = 0; i < k; i++) {
            Job j = queue.dequeue();
            if (j != null) stack.push(j);
        }
    }

    private void cmdCommit() {
        while (!stack.isEmpty()) {
            Job j = stack.pop();
            bitacora.addLast(j);
        }
    }

    private void cmdRollback(String[] parts) {
        if (parts.length < 2) {
            System.out.println("ERROR: ROLLBACK requiere un número.");
            return;
        }
        int m = parsePositiveInt(parts[1]);
        if (m <= 0) {
            System.out.println("ERROR: Número inválido para ROLLBACK.");
            return;
        }
        int toRevert = Math.min(m, bitacora.size());


        ArrayStack<Job> temp = new ArrayStack<>();
        for (int i = 0; i < toRevert; i++) {
            Job j = bitacora.removeLast();
            if (j != null) temp.push(j);
        }
        while (!temp.isEmpty()) {
            queue.enqueueFront(temp.pop());
        }
    }

    private void printFinal() {
        System.out.println("=== ESTADO FINAL ===");
        System.out.println("QUEUE (pendientes): " + queue);
        System.out.println("STACK (procesando): " + stack);
        System.out.println("BITÁCORA (confirmados): " + bitacora);
    }


    @SuppressWarnings("unused")
    private void printActual() {
        System.out.println("=== ESTADO ACTUAL ===");
        System.out.println("QUEUE (pendientes): " + queue);
        System.out.println("STACK (procesando): " + stack);
        System.out.println("BITÁCORA (confirmados): " + bitacora);
    }

    private void run() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = br.readLine()) != null) {
            String raw = line.trim();
            if (raw.isEmpty()) continue;

            String[] parts = raw.split("\\s+");
            String cmd = parts[0].toUpperCase();

            switch (cmd) {
                case "ADD":
                    cmdAdd(parts);
                    break;
                case "PROCESS":
                    cmdProcess(parts);
                    break;
                case "COMMIT":
                    cmdCommit();
                    break;
                case "ROLLBACK":
                    cmdRollback(parts);
                    break;
                case "PRINT":
                    printActual();
                    break;
                case "END":
                    printFinal();
                    return;
                default:
                    System.out.println("ERROR: Comando no reconocido -> " + parts[0]);
            }
        }

        printFinal();
    }

    public static void main(String[] args) throws Exception {
        new JobBatchSimulator().run();
    }
}
