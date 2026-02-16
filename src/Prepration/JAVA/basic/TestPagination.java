package Prepration.JAVA.basic;

import java.util.HashMap;
import java.util.Map;
public class TestPagination {

    public static Map<String, Map<String, Integer>> calculateProportionalQueryParams(int limit, int offset, int primaryCount, int delegatedCount) {
        int totalCount = primaryCount + delegatedCount;

        double primaryRatio = (double) primaryCount / totalCount;
        double delegatedRatio = (double) delegatedCount / totalCount;

        int primaryLimit = (int) Math.round(limit * primaryRatio);
        int delegatedLimit = limit - primaryLimit;

        int primaryOffset = (int) Math.round(offset * primaryRatio);
        int delegatedOffset = offset - primaryOffset;

        Map<String, Integer> primaryParams = new HashMap<>();
        primaryParams.put("limit", primaryLimit);
        primaryParams.put("offset", primaryOffset);

        Map<String, Integer> delegatedParams = new HashMap<>();
        delegatedParams.put("limit", delegatedLimit);
        delegatedParams.put("offset", delegatedOffset);

        Map<String, Map<String, Integer>> result = new HashMap<>();
        result.put("primary", primaryParams);
        result.put("delegated", delegatedParams);

        return result;
    }

    public static void main(String[] args) {
        int limit = 5;
        int offset = 1;
        int primaryCount = 85;
        int delegatedCount = 15;

        for (int i = 0; i < 20; i++) {
            Map<String, Map<String, Integer>> pagination = calculateProportionalQueryParams(limit, offset, primaryCount, delegatedCount);
            offset += limit;
            System.out.println("Primary: " + pagination.get("primary"));
            System.out.println("Delegated: " + pagination.get("delegated"));
        }

    }
}
