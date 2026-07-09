package com.leetcode.tasks.common.PascalsTriangle;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle {

    public static void main(String[] args) {
        PascalsTriangle pascalsTriangle = new PascalsTriangle();

        System.out.println(pascalsTriangle.generate(10));
    }


    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle = new ArrayList<>(numRows);

        for (int i = 1; i <= numRows; i++) {
            List<Integer> edge = new ArrayList<>(i);
            for (int j = 0; j < i; j++) {
                edge.add(1);
            }
            triangle.add(edge);
        }

        // we skip first 2 rows, thy are 1; 1,1
        for (int i = 2; i < numRows; i++) {

            List<Integer> predecessor = triangle.get(i-1);
            List<Integer> edgeToUpdate = triangle.get(i);

            // start from 1 since first element always 1, and ends with -2 since last element always is 1
            for (int j = 1; j < edgeToUpdate.size() - 1; j++) {
                Integer left = predecessor.get(j - 1);
                Integer right = predecessor.get(j);

                edgeToUpdate.set(j, left + right);
            }
        }

        return triangle;
    }
}
