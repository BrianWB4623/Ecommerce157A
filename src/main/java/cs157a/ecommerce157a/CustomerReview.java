package cs157a.ecommerce157a;

public record CustomerReview(
    String firstName,
    Integer starRating,
    String review
) {
    public String ratingDescription() {
        return switch (starRating) {
            case 5 -> "Excellent";
            case 4 -> "Good";
            case 3 -> "Average";
            case 2 -> "Poor";
            case 1 -> "Very poor";
            default -> "Unrated";
        };
    }
}
