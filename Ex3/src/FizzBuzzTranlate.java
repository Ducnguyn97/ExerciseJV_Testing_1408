public class FizzBuzzTranlate {

    public static int isContain3(int number) {
        int tensNumber = number/10;
        int unitNumber= number % 10;
        int result = 0;
        if(unitNumber == 3 || tensNumber == 3){
            result = 3;
        }
        return result;
    }
    public static int isContain5(int number) {
        int tensNumber = number/10;
        int unitNumber= number % 10;
        int result = 0;
        if(unitNumber == 5 || tensNumber == 5){
            result = 3;
        }
        return result;
    }


    public static String FizzBuzz(int number) {
        String result = "";
        if(number <0 || number >= 100) {
            result = "Out of range";
        }else {
            if (number % 3 == 0 || isContain3(number)==3) {
                result += "Fizz";
            }
            if (number % 5 == 0 || isContain5(number) ==5) {
                result += "Buzz";
            }
            if(result.isEmpty()) {
                result = ""+number;
            }
        }
        return result;
    }

    public static String readNumber(int number) {
        String result = "";
        int tensNumber = number/10;
        int unitNumber= number % 10;
        if(number <0 || number >= 100){
            result = "Out of range";
        }else {
            if (tensNumber > 1) {
                switch (tensNumber) {
                    case 2 -> result += "Twenty";
                    case 3 -> result += "Thirty";
                    case 4 -> result += "Forty";
                    case 5 -> result += "Fifty";
                    case 6 -> result += "Sixty";
                    case 7 -> result += "Seventy";
                    case 8 -> result += "Eighty";
                    case 9 -> result += "Ninety";
                }
                if (unitNumber > 0) {
                    result += " - ";
                    switch (unitNumber) {
                        case 1 -> result += "One";
                        case 2 -> result += "Two";
                        case 3 -> result += "Three";
                        case 4 -> result += "Four";
                        case 5 -> result += "Five";
                        case 6 -> result += "Six";
                        case 7 -> result += "Seven";
                        case 8 -> result += "Eight";
                        case 9 -> result += "Nine";
                    }
                }
            } else if (tensNumber == 1) {
                switch (unitNumber) {
                    case 0 -> result += "Ten";
                    case 1 -> result += "Eleven";
                    case 2 -> result += "Twelve";
                    case 3 -> result += "Thirteen";
                    case 4 -> result += "Fourteen";
                    case 5 -> result += "Fifteen";
                    case 6 -> result += "Sixteen";
                    case 7 -> result += "Seventeen";
                    case 8 -> result += "Eighteen";
                    case 9 -> result += "Nineteen";
                }
            } else if (tensNumber == 0) {
                switch (unitNumber) {
                    case 0 -> result += "zero";
                    case 1 -> result += "one";
                    case 2 -> result += "two";
                    case 3 -> result += "three";
                    case 4 -> result += "four";
                    case 5 -> result += "five";
                    case 6 -> result += "six";
                    case 7 -> result += "seven";
                    case 8 -> result += "eight";
                    case 9 -> result += "nine";
                }
            }
        }
        return result;
    }
}
