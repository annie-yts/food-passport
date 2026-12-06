package use_case.bucket_list;

import use_case.RecipeData;

/** Identifies the user, dish and desired membership for a bucket-list change. */
public final class BucketListInputData {
    public final String userId;
    public final RecipeData dish;
    public final boolean saved;

    /**
     * Describes the desired saved state of one dish for one user.
     *
     * @param userId stable ID of the passport owner
     * @param dish recipe associated with this operation
     * @param saved whether the dish should be saved
     */
    public BucketListInputData(String userId, RecipeData dish, boolean saved) {
        this.userId = userId;
        this.dish = dish;
        this.saved = saved;
    }
}
