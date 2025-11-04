public class фигуры {
        public static void main(String[] args) {

            pattern1(5);
            pattern2(4, 10);
            pattern3(7);
            pattern4(5, 7);
            pattern5(7);
            pattern6(9);
            pattern7(9);
            pattern8(11, 14);
            pattern9(5);
            pattern10(11);
            pattern11(6);
            pattern12(6, 10);
            pattern13(14);
            pattern14(11);
            pattern15(17, 14);
            pattern16(8);
            pattern17(7);
            pattern18(7, 9);
            pattern19(13);
            pattern20(11);
            pattern21(12, 10);
            pattern22(13, 9, 2);
            pattern23(8, 15);
            pattern24(12);
            pattern25(10);
            pattern26(13, 10);
            pattern27(11);
            pattern28(9);
            pattern29(13, 9);
            pattern30(8);
            pattern31(11);
            pattern32(11);
            pattern33(10);

                 }

    // Pattern 1: h >= 1 (in example: h = 5)
    public static void pattern1(int h) {
        System.out.println("\nPattern 1 (h=" + h + "):");

        for (int row = 1; row <= h; row++) {
            for (int col = 1; col <= row; col++) {

                if ((row + col) % 2 == 0) {
                    System.out.print('a');
                } else {
                    System.out.print('b');
                }
            }
            System.out.println(); // Move to next line after each row
        }
    }

    // Pattern 2: h >= 1, w >= 1 (in example: h = 4, w = 10)
    public static void pattern2(int h, int w) {
        System.out.println("\nPattern 2 (h=" + h + ", w=" + w + "):");

        for (int row = 0; row < h; row++) {
            for (int col = 0; col < w; col++) {

                int patternType = (col + row) % 4;
                if (patternType < 2) {
                    System.out.print('a');
                } else {
                    System.out.print('b');
                }
            }
            System.out.println();
        }
    }

    // Pattern 3: h >= 2 (in example: h = 7)
    public static void pattern3(int h) {
        System.out.println("\nPattern 3 (h=" + h + "):");


        System.out.print('/');
        for (int i = 0; i < h - 2; i++) {
            System.out.print('_');
        }
        System.out.println('\\');


        for (int i = 0; i < h - 2; i++) {
            System.out.print('|');
            for (int j = 0; j < h - 2; j++) {
                System.out.print(' ');
            }
            System.out.println('|');
        }


        System.out.print('\\');
        for (int i = 0; i < h - 2; i++) {
            System.out.print('_');
        }
        System.out.println('/');
    }

    // Pattern 4: h >= 3, w >= 3 (in example: h = 5, w = 7)
    public static void pattern4(int h, int w) {
        System.out.println("\nPattern 4 (h=" + h + ", w=" + w + "):");


        System.out.print('*');
        for (int i = 0; i < w - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');


        for (int row = 0; row < h - 2; row++) {
            System.out.print('|');
            for (int col = 0; col < w - 2; col++) {
                System.out.print(' ');
            }
            System.out.println('|');
        }


        System.out.print('*');
        for (int i = 0; i < w - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');
    }

    // Pattern 5: h >= 3 (in example: h = 7)
    public static void pattern5(int h) {
        System.out.println("\nPattern 5 (h=" + h + "):");


        int spaces = h - 2;
        int stars = 1;

        for (int i = 0; i < h - 2; i++) {

            for (int j = 0; j < spaces; j++) {
                System.out.print(' ');
            }

            for (int j = 0; j < stars; j++) {
                System.out.print('*');
            }
            System.out.println();
            spaces--;
            stars += 2;
        }


        System.out.print('*');
        for (int i = 0; i < (h - 2) * 2 - 1; i++) {
            System.out.print('-');
        }
        System.out.println('*');

        for (int i = 0; i < h - 2; i++) {
            System.out.print('|');
            for (int j = 0; j < (h - 2) * 2 - 1; j++) {
                System.out.print(' ');
            }
            System.out.println('|');
        }

        System.out.print('*');
        for (int i = 0; i < (h - 2) * 2 - 1; i++) {
            System.out.print('-');
        }
        System.out.println('*');
    }

    // Pattern 6: s >= 1 (in example: s = 9)
    public static void pattern6(int s) {
        System.out.println("\nPattern 6 (s=" + s + "):");


        for (int i = 0; i < s; i++) {
            System.out.print('*');
        }
        System.out.println();


        for (int row = 1; row < s - 1; row++) {

            System.out.print(' ');


            for (int col = 1; col < s - 1; col++) {
                if (row == s / 2) {

                    if (col < s / 2) {
                        System.out.print(' ');
                    } else {
                        System.out.print('*');
                    }
                } else if (col == row || col == s - 1 - row) {
                    System.out.print('*');
                } else {
                    System.out.print(' ');
                }
            }


            System.out.println(' ');
        }


        for (int i = 0; i < s; i++) {
            System.out.print('*');
        }
        System.out.println();
    }


    public static void pattern7(int h) {
        System.out.println("\nPattern 7 (h=" + h + "):");

        int mid = h / 2; // Middle row

        for (int row = 0; row < h; row++) {

            if (row == 0 || row == h - 1) {
                System.out.print("* ");
            } else {
                System.out.print("|");


                int distFromMid = Math.abs(row - mid);


                for (int i = 0; i < mid; i++) {
                    if (i < distFromMid) {
                        System.out.print(" ");
                    } else if (i == distFromMid) {
                        System.out.print("\\");
                    } else {
                        System.out.print(" ");
                    }
                }


                if (row == mid) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

                for (int i = mid - 1; i >= 0; i--) {
                    if (i < distFromMid) {
                        System.out.print(" ");
                    } else if (i == distFromMid) {
                        System.out.print("/");
                    } else {
                        System.out.print(" ");
                    }
                }

                System.out.print("|");
            }
            System.out.println();
        }
    }

    // Pattern 8: h >= 3, w >= 3 (in example: h = 11, w = 14)
    public static void pattern8(int h, int w) {
        System.out.println("\nPattern 8 (h=" + h + ", w=" + w + "):");


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();


        for (int row = 0; row < h - 2; row++) {
            System.out.print("|");


            int stars;
            if (row < (h - 2) / 2) {
                stars = w - 4 - row * 2;
            } else {
                stars = row * 2 - (h - 6);
            }


            stars = Math.max(0, Math.min(stars, w - 2));


            int spaces = (w - 2 - stars) / 2;


            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }


            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }

            System.out.println("|");
        }


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // Pattern 9: s >= 1, s is odd (in example: s = 5)
    public static void pattern9(int s) {
        System.out.println("\nPattern 9 (s=" + s + "):");

        int mid = s / 2;

        for (int row = 0; row < s; row++) {

            int spaces = Math.abs(mid - row);
            int stars = s - 2 * spaces;


            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    // Pattern 10: w >= 3, w is odd (in example: w = 11)
    public static void pattern10(int w) {
        System.out.println("\nPattern 10 (w=" + w + "):");

        int mid = w / 2;

        for (int row = 0; row <= mid; row++) {

            int leftStars = mid - row + 1;
            for (int i = 0; i < leftStars; i++) {
                System.out.print("*");
            }


            int spaces = 2 * row - 1;
            if (row > 0) {
                for (int i = 0; i < spaces; i++) {
                    System.out.print(" ");
                }
            }


            int rightStars = mid - row + 1;
            if (row == 0) {

                System.out.println();
            } else {
                for (int i = 0; i < rightStars; i++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

    // Pattern 11: s >= 1 (in example: s = 6)
    public static void pattern11(int s) {
        System.out.println("\nPattern 11 (s=" + s + "):");

        for (int i = 0; i < s; i++) {
            System.out.print("*");
        }
        System.out.println();


        for (int row = 1; row < s - 1; row++) {
            System.out.print(" *");


            for (int col = 2; col < s - 1; col++) {
                if (col <= s - 1 - row) {
                    System.out.print("$");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println("*");
        }


        for (int row = s - 2; row >= 1; row--) {
            if (row == s - 2) {

                System.out.println("  *");
            } else {
                System.out.print(" ");
                for (int i = 0; i < row; i++) {
                    System.out.print(" *");
                }
                System.out.println();
            }
        }
    }

    // Pattern 12: h >= 1, w >= 1 (in example: h = 6, w = 10)
    public static void pattern12(int h, int w) {
        System.out.println("\nPattern 12 (h=" + h + ", w=" + w + "):");

        for (int row = 0; row < h; row++) {
            int patternWidth = w - row; // Width decreases each row

            for (int col = 0; col < patternWidth; col++) {
                if (row % 4 == 0) { // abab pattern
                    System.out.print(col % 2 == 0 ? 'a' : 'b');
                } else if (row % 4 == 1) { // ccdd pattern
                    System.out.print(col % 4 < 2 ? 'c' : 'd');
                } else if (row % 4 == 2) { // baba pattern (reverse)
                    System.out.print(col % 2 == 0 ? 'b' : 'a');
                } else { // ddcc pattern
                    System.out.print(col % 4 < 2 ? 'd' : 'c');
                }
            }
            System.out.println();
        }
    }

    // Pattern 13: w >= 3 (in example: w = 14)
    public static void pattern13(int w) {
        System.out.println("\nPattern 13 (w=" + w + "):");


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();


        int height = w / 2 + 1;
        for (int row = 0; row < height; row++) {
            System.out.print("|");


            int exclamations;
            if (row < height / 2) {
                exclamations = row + 1;
            } else {
                exclamations = height - row;
            }


            int totalSpaces = w - 2 - exclamations;
            int leftSpaces = totalSpaces / 2;
            int rightSpaces = totalSpaces - leftSpaces;


            for (int i = 0; i < leftSpaces; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i < exclamations; i++) {
                System.out.print("!");
            }


            for (int i = 0; i < rightSpaces; i++) {
                System.out.print(" ");
            }

            System.out.println("|");
        }


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // Pattern 14: w >= 3 (in example: w = 11)
    public static void pattern14(int w) {
        System.out.println("\nPattern 14 (w=" + w + "):");

        int h = w;

        for (int row = 0; row < h; row++) {

            if (row % 2 == 0) {
                for (int i = 0; i < w; i++) {
                    System.out.print("-");
                }
                System.out.println();
            }


            int exclamations = w - row;
            if (exclamations < 2) exclamations = 1;

            if (row % 2 == 1) {

                System.out.print(" ");
                for (int i = 0; i < exclamations; i++) {
                    System.out.print("!");
                }

                for (int i = exclamations; i < w - 1; i++) {
                    System.out.print(" ");
                }
            } else {

                for (int i = 0; i < exclamations; i++) {
                    System.out.print("!");
                }

                for (int i = exclamations; i < w; i++) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


        for (int i = 0; i < w; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // Pattern 15: h >= 3, w >= 3 (in example: h = 17, w = 14)
    public static void pattern15(int h, int w) {
        System.out.println("\nPattern 15 (h=" + h + ", w=" + w + "):");


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();


        for (int row = 0; row < h - 2; row++) {
            System.out.print("|");

            int exclamations;
            if (row < 4) {
                exclamations = row + 1;
            } else if (row < 7) {
                exclamations = 7 - row;
            } else if (row < 10) {
                exclamations = row - 3;
            } else if (row < 13) {
                exclamations = 15 - row;
            } else {
                exclamations = row - 11;
            }

            exclamations = Math.min(exclamations, w - 2);


            int spaces = w - 2 - exclamations;


            if (row % 3 == 0) {

                for (int i = 0; i < exclamations; i++) {
                    System.out.print("!");
                }
                for (int i = 0; i < spaces; i++) {
                    System.out.print(" ");
                }
            } else if (row % 3 == 1) {

                for (int i = 0; i < spaces; i++) {
                    System.out.print(" ");
                }
                for (int i = 0; i < exclamations; i++) {
                    System.out.print("!");
                }
            } else {

                int leftSpaces = spaces / 2;
                int rightSpaces = spaces - leftSpaces;
                for (int i = 0; i < leftSpaces; i++) {
                    System.out.print(" ");
                }
                for (int i = 0; i < exclamations; i++) {
                    System.out.print("!");
                }
                for (int i = 0; i < rightSpaces; i++) {
                    System.out.print(" ");
                }
            }

            System.out.println("|");
        }


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // Pattern 16: s >= 2, s is even (in example: s = 8)
    public static void pattern16(int s) {
        System.out.println("\nPattern 16 (s=" + s + "):");

        int mid = s / 2;


        for (int row = 0; row < mid; row++) {

            for (int i = 0; i < mid - row - 1; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i <= row; i++) {
                System.out.print("/");
            }


            for (int i = 0; i <= row; i++) {
                System.out.print("\\");
            }

            System.out.println();
        }


        for (int row = mid - 1; row >= 0; row--) {

            for (int i = 0; i < mid - row - 1; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i <= row; i++) {
                System.out.print("\\");
            }


            for (int i = 0; i <= row; i++) {
                System.out.print("/");
            }

            System.out.println();
        }
    }

    // Pattern 17: s >= 2 (in example: s = 7)
    public static void pattern17(int s) {
        System.out.println("\nPattern 17 (s=" + s + "):");


        System.out.print('*');
        for (int i = 0; i < s - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');


        for (int layer = 1; layer <= s / 2; layer++) {

            for (int i = 0; i < layer; i++) {
                System.out.print('|');
            }
            System.out.print('*');
            for (int i = 0; i < s - 2 - 2 * layer; i++) {
                System.out.print('-');
            }
            if (s - 2 - 2 * layer >= 0) {
                System.out.print('*');
            }
            for (int i = 0; i < layer; i++) {
                System.out.print('|');
            }
            System.out.println();


            if (layer == s / 2 && s % 2 == 1) {
                continue;
            }


            for (int i = 0; i < layer; i++) {
                System.out.print('|');
            }
            System.out.print('*');
            for (int i = 0; i < s - 2 - 2 * layer; i++) {
                System.out.print('-');
            }
            if (s - 2 - 2 * layer >= 0) {
                System.out.print('*');
            }
            for (int i = 0; i < layer; i++) {
                System.out.print('|');
            }
            System.out.println();
        }


        System.out.print('*');
        for (int i = 0; i < s - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');
    }

    // Pattern 18: h, w = 3, 5, 7, ... (in example: h = 7, w = 9)
    public static void pattern18(int h, int w) {
        System.out.println("\nPattern 18 (h=" + h + ", w=" + w + "):");


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();


        for (int row = 0; row < h - 2; row++) {
            System.out.print("|");

            for (int col = 0; col < (w - 2) / 2; col++) {
                if (row % 2 == 0) {
                    System.out.print("*|");
                } else {
                    System.out.print("-|");
                }
            }


            if ((w - 2) % 2 == 1) {
                if (row % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("-");
                }
            }

            System.out.println("|");
        }


        System.out.print(" ");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    // Pattern 19: h >= 1 (in example: h = 13)
    public static void pattern19(int h) {
        System.out.println("\nPattern 19 (h=" + h + "):");

        for (int row = 0; row < h; row++) {

            int slashes = h - row;


            for (int i = 0; i < row; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i < slashes; i++) {
                System.out.print("\\ ");
            }

            System.out.println();
        }
    }

    // Pattern 20: w >= 3, w is odd (in example: w = 11)
    public static void pattern20(int w) {
        System.out.println("\nPattern 20 (w=" + w + "):");

        int mid = w / 2;

        for (int row = 0; row <= mid; row++) {

            for (int i = 0; i <= row; i++) {
                System.out.print("*");
            }

            int spaces = mid - row;
            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }


            if (row < mid) {
                System.out.print("*");
            }


            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }


            for (int i = 0; i <= row; i++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    // Pattern 21: w >= 2, w is even, h >= 2 (in example: w = 12, h = 23)
    public static void pattern21(int w, int h) {
        System.out.println("\nPattern 21 (w=" + w + ", h=" + h + "):");


        System.out.print("+");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");


        for (int row = 0; row < h - 2; row++) {
            System.out.print("|");


            int starCount = w / 2 - 1;
            int offset = row % 4;

            if (offset == 0 || offset == 1) {

                for (int i = 0; i < starCount; i++) {
                    System.out.print("*");
                }
                for (int i = 0; i < w - 2 - starCount; i++) {
                    System.out.print(" ");
                }
            } else {
                // Stars on right
                for (int i = 0; i < w - 2 - starCount; i++) {
                    System.out.print(" ");
                }
                for (int i = 0; i < starCount; i++) {
                    System.out.print("*");
                }
            }

            System.out.println("|");
        }


        System.out.print("*");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println("*");
    }

    // Pattern 22: w >=1, h >= 1, s >= 1 (in example: w = 13, h = 9, s = 2)
    public static void pattern22(int w, int h, int s) {
        System.out.println("\nPattern 22 (w=" + w + ", h=" + h + ", s=" + s + "):");


        System.out.print("+");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");


        for (int row = 0; row < h - 2; row++) {
            System.out.print("|");

            for (int col = 0; col < w - 2; col++) {

                boolean isStar = (col % (s + 1) < s) && (row % (s + 1) < s);

                if ((row + col) % 2 == 0 && isStar) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println("|");
        }


        System.out.print("+");
        for (int i = 0; i < w - 2; i++) {
            System.out.print("-");
        }
        System.out.println("+");
    }

    // Pattern 23: h >= 1, w >= 1 (in example: h = 8, w = 15)
    public static void pattern23(int h, int w) {
        System.out.println("\nPattern 23 (h=" + h + ", w=" + w + "):");

        for (int row = 0; row < h; row++) {

            for (int i = 0; i < row; i++) {
                System.out.print(" ");
            }


            for (int col = 0; col < w - row; col++) {
                System.out.print(col % 10);
            }

            System.out.println();
        }
    }

    // Pattern 24: s >= 2, s is even (in example: s = 12)
    public static void pattern24(int s) {
        System.out.println("\nPattern 24 (s=" + s + "):");

        int mid = s / 2;


        for (int row = 0; row < mid; row++) {

            for (int i = 0; i < row; i++) {
                System.out.print(" ");
            }


            System.out.print("*");


            int innerWidth = s - 2 - 2 * row;
            if (innerWidth > 0) {
                for (int i = 0; i < innerWidth; i++) {
                    System.out.print("#");
                }

                System.out.print("*");
            }

            System.out.println();
        }


        for (int row = mid - 1; row >= 0; row--) {

            for (int i = 0; i < row; i++) {
                System.out.print(" ");
            }


            System.out.print("*");


            int innerWidth = s - 2 - 2 * row;
            if (innerWidth > 0) {
                for (int i = 0; i < innerWidth; i++) {
                    System.out.print("#");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }

    // Pattern 25: s >= 2, s is even (in example: s = 10)
    public static void pattern25(int s) {
        System.out.println("\nPattern 25 (s=" + s + "):");

        int mid = s / 2;


        for (int row = 0; row < mid; row++) {

            for (int i = 0; i < mid - row - 1; i++) {
                System.out.print(" ");
            }


            for (int num = 0; num <= row; num++) {
                System.out.print(num % 10);
            }
            System.out.println();
        }


        for (int row = mid - 1; row >= 0; row--) {

            for (int i = 0; i < mid - row - 1; i++) {
                System.out.print(" ");
            }


            for (int num = row; num >= 0; num--) {
                System.out.print(num % 10);
            }
            System.out.println();
        }
    }

    // Pattern 26: h >= 4, h is even, w >= 3 (in example: w = 13, h = 10)
    public static void pattern26(int w, int h) {
        System.out.println("\nPattern 26 (w=" + w + ", h=" + h + "):");


        System.out.print('*');
        for (int i = 0; i < w - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');


        for (int row = 0; row < h - 2; row++) {
            System.out.print('|');

            for (int col = 0; col < w - 2; col++) {

                if (col == row % (w - 2)) {
                    System.out.print('\\');
                } else {
                    System.out.print(' ');
                }
            }

            System.out.println('|');
        }


        System.out.print('*');
        for (int i = 0; i < w - 2; i++) {
            System.out.print('-');
        }
        System.out.println('*');
    }

    // Pattern 27: s >= 5, s is odd (in example: s = 11)
    public static void pattern27(int s) {
        System.out.println("\nPattern 27 (s=" + s + "):");


        for (int row = 0; row < s; row++) {
            if (row % 2 == 0) {

                for (int i = 0; i < s; i++) {
                    System.out.print('*');
                }
            } else {

                System.out.print('*');
                for (int i = 0; i < s - 2; i++) {
                    System.out.print('-');
                }
                System.out.print('*');
            }
            System.out.println();
        }
    }

    // Pattern 28: h >= 1 (in example: h = 9)
    public static void pattern28(int h) {
        System.out.println("\nPattern 28 (h=" + h + "):");

        int width = h * 2;

        for (int row = 0; row < h; row++) {

            int currentNumber = Math.min(row, h - 1 - row);


            for (int col = 0; col < width; col++) {
                int distanceFromCenter = Math.abs(col - (width / 2));
                int maxNumberInCol = Math.min(row, h - 1 - row);

                if (distanceFromCenter <= row && distanceFromCenter <= h - 1 - row) {
                    System.out.print(currentNumber);
                } else {
                    System.out.print(' ');
                }
            }
            System.out.println();
        }
    }

    // Pattern 29: w and h >= 5, w and h are odd (in example: w = 13, h = 9)
    public static void pattern29(int w, int h) {
        System.out.println("\nPattern 29 (w=" + w + ", h=" + h + "):");

        int midRow = h / 2;

        for (int row = 0; row < h; row++) {
            if (row == 0 || row == midRow || row == h - 1) {

                System.out.print('*');
                for (int i = 0; i < w - 2; i++) {
                    System.out.print('-');
                }
                System.out.println('*');
            } else {

                System.out.print('|');
                for (int i = 0; i < w - 2; i++) {
                    System.out.print(' ');
                }
                System.out.println('|');
            }
        }
    }

    // Pattern 30: s >= 3 (in example: s = 8)
    public static void pattern30(int s) {
        System.out.println("\nPattern 30 (s=" + s + "):");


        for (int i = 0; i < s; i++) {
            System.out.print('*');
        }
        System.out.println();


        for (int row = 1; row < s - 1; row++) {
            System.out.print(" *");


            for (int col = 2; col < s - 1; col++) {
                if (row == 1 || row == s - 2) {

                    System.out.print('#');
                } else if (col == 2 || col == s - 2) {

                    System.out.print('#');
                } else {

                    System.out.print(' ');
                }
            }

            System.out.println("*");
        }


        for (int i = 0; i < s; i++) {
            System.out.print('*');
        }
        System.out.println();
    }

    // Pattern 31: s >= 3, s is odd (in example: s = 11)
    public static void pattern31(int s) {
        System.out.println("\nPattern 31 (s=" + s + "):");

        int mid = s / 2;

        for (int row = 0; row < s; row++) {

            int leftHashes;
            if (row <= mid) {
                leftHashes = mid - row + 1;
            } else {
                leftHashes = row - mid + 1;
            }

            for (int i = 0; i < leftHashes; i++) {
                System.out.print('#');
            }


            int spaces = Math.abs(mid - row) * 2 - 1;
            if (spaces > 0) {
                for (int i = 0; i < spaces; i++) {
                    System.out.print(' ');
                }
            } else {
                System.out.print(' ');
            }


            int rightStars;
            if (row <= mid) {
                rightStars = row + 1;
            } else {
                rightStars = s - row;
            }

            for (int i = 0; i < rightStars; i++) {
                System.out.print('*');
            }

            System.out.println();
        }
    }

    // Pattern 32: s >= 3, s is odd (in example: s = 11)
    public static void pattern32(int s) {
        System.out.println("\nPattern 32 (s=" + s + "):");

        int mid = s / 2;
        int number = 0;


        for (int row = 0; row <= mid; row++) {

            for (int i = 0; i < mid - row; i++) {
                System.out.print(" ");
            }


            for (int col = 0; col < 2 * row + 1; col++) {
                System.out.print(number % 10);
                number++;
            }
            System.out.println();
        }


        for (int row = mid - 1; row >= 0; row--) {

            for (int i = 0; i < mid - row; i++) {
                System.out.print(" ");
            }


            for (int col = 0; col < 2 * row + 1; col++) {
                System.out.print(number % 10);
                number++;
            }
            System.out.println();
        }
    }

    // Pattern 33: s = 4, 7, 10, 13, 16, ... (in example: s = 10)
    public static void pattern33(int s) {
        System.out.println("\nPattern 33 (s=" + s + "):");


        int boxes = (s + 2) / 3;

        for (int row = 0; row < s; row++) {
            int boxRow = row % 3;

            if (boxRow == 0) {

                for (int box = 0; box < boxes; box++) {
                    System.out.print("*--*");
                    if (box < boxes - 1) {
                        System.out.print(" ");
                    }
                }
            } else if (boxRow == 1) {

                for (int box = 0; box < boxes; box++) {
                    System.out.print("|  |");
                    if (box < boxes - 1) {
                        System.out.print(" ");
                    }
                }
            } else {

                for (int box = 0; box < boxes; box++) {
                    System.out.print("*--*");
                    if (box < boxes - 1) {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
    }
}
