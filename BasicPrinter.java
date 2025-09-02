class BasicPrinter implements Print {
    @Override
    public void print(String content) {
        System.out.println("[PRINT] " + content);
    }
}