package com.leetcode.tasks.common.ZigzagConversion;

import java.util.Arrays;

public class ZigZagConversation {

    public static void main(String[] args) {
        ZigZagConversation zigZagConversation = new ZigZagConversation();
        String s = "PAYPALISHIRING";
        int rowNumber = 4;

        System.out.println(zigZagConversation.convertNoSpaces(s, rowNumber));
        System.out.println(zigZagConversation.convertUsingIndices(s, rowNumber));
    }

    public String convertUsingIndices(String s, int numRows) {
        if(numRows == 1) {
            return s;
        }

        char[] charArray = s.toCharArray();
        StringBuilder stringBuilder = new StringBuilder();

        for (int row = 0; row < numRows; row++) {

            int start = row;
            while (start < charArray.length) {
                stringBuilder.append(charArray[start]);

                if(row % 2 == 0) {
                    start = start + (numRows + 1);
                } else {
                    start = start + (numRows / 2 + row);
                }
            }
        }

        return stringBuilder.toString();
    }

    /*
    PAYPALISHIRING

    0   4   8   12
    P   A   H   N
  1 A P L S I I G
    Y   I   R
    2   6   10

    PAHN
    APLSIIG
    YIR

    0     6    11
    P     I    N
    A   L S  I G
    Y A   H R
    P     I

    ABC

    A C
    B
     */
    public String convert(String s, int numRows) {

        if(numRows == 1) {
            return s;
        }

        int columns = Math.max(s.length() - 1, 1);

        char[][] matrix = new char[numRows][columns];
        for (char[] row : matrix) {
            Arrays.fill(row, ' ');
        }
        char[] charArray = s.toCharArray();

        int row = 0;
        int column = 0;

        // сначала опускаемся
        boolean desc = true;

        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            matrix[row][column] = c;

            if (desc) {
                row++;
                if (row == numRows - 1) {
                    desc = false;
                }
            } else {
                row--;
                column+=1;

                if (row == 0) {
                    desc = true;
                }
            }

        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < columns; j++) {

                if(matrix[i][j] != ' ') {
                    result.append(matrix[i][j]);
                }
            }
        }

        return result.toString();
    }


    /*
        Очередное должбоебской условие задачи, там пробелы вообще не нужны.
        Решене чат гпт
     */
    public String convertNoSpaces(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = true;

        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            if (currentRow == 0) {
                goingDown = true;
            } else if (currentRow == numRows - 1) {
                goingDown = false;
            }

            currentRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder(s.length());

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}
