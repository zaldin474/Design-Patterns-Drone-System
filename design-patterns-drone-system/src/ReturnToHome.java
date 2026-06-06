class ReturnToHome implements LandingStrategy {
    @Override
    public void land() {
        System.out.println("Returning to base coordinates using GPS...");
    }
}