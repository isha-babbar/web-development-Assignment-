package backtracking;

public class RegexMatching {

    static boolean isValidPattern(String Q) { // check string proper pattern input contain karti hai
        if (Q == null || Q.length() == 0) { // string must be not null
            return false;
        }
        if (Q.charAt(0) == '+') { // do not start with + symbol
            return false;
        }

        for (int i = 0; i < Q.length(); i++) { // not contain ++ two plus sign
            char ch = Q.charAt(i);
            if (!Character.isUpperCase(ch) && ch != '+') {
                return false;
            }
            if (ch == '+' && i + 1 < Q.length() && Q.charAt(i + 1) == '+') {
                return false;
            }
        }
        return true; // if pattern is correct return
    }

    static boolean solve(String P, String Q, int pi, int qi) { // pi or qi is indexes
        if (pi == P.length() && qi == Q.length()) { // pattern valid 
            return true;
        }
        if (qi == Q.length()) { // Q string is on last index but P not so invalid pattern
            return false;
        }
        if (pi == P.length()) { // P String is on last index but Q not so invlid pattern
            return false;
        }

        char patternChar = Q.charAt(qi); // current character of Q 
        char stringChar = P.charAt(pi); // current character of P
        boolean hasPlus = (qi + 1 < Q.length()) && (Q.charAt(qi + 1) == '+'); // check karega ky current ke baad + hai

        if (hasPlus) { // plus milgaya
            if (stringChar != patternChar) // P & Q contain differet character on same index so combination is impossible
                return false;
            return solve(P, Q, pi + 1, qi + 2) || solve(P, Q, pi + 1, qi); // backtracking
        } else {
            if (stringChar == patternChar)
                return solve(P, Q, pi + 1, qi + 1); // backtracking
            else
                return false;
        }
    }

    static String regexMatch(String P, String Q) {
        if (!isValidPattern(Q))
            return "Invalid Pattern";
        return solve(P, Q, 0, 0) ? "True" : "False";
    }

    public static void main(String[] args) {
        System.out.println("<============================>");
        System.out.println(regexMatch("AAAB", "A+B")); // True
        System.out.println(regexMatch("AABB", "A+B+")); // True
        System.out.println(regexMatch("AAAB", "+AB")); // Invalid Pattern
        System.out.println(regexMatch("AABA", "AA")); // False
        System.out.println("<=============================>");
        
    }
}
