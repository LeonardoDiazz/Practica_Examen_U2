class Job {
    private final String id;
    public Job(String id) { this.id = id; }
    public String getId() { return id; }
    @Override public String toString() { return id; }
}
