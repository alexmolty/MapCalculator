package Calculator;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MapCalculatorInteger {
    static Map<String, BinaryOperator<Integer>> mapOperations;

    static {
        mapOperations = new HashMap<>();
        mapOperations.put("+", (a, b) -> a + b);
        mapOperations.put("*", (a, b) -> a * b);
        mapOperations.put("-", (a, b) -> a - b);
        mapOperations.put("/", (a, b) -> a / b);
    }

    public static Integer computeExpression(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        // формирование массива операндов и операторов
        List<String> operandsAndOperations = new ArrayList<>();
        String regex = "(\\d+|[-+*/])"; // целое число или оператор
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            operandsAndOperations.add(matcher.group());
        }


        // обработка массива
        if (str.charAt(0) == '-') {
            operandsAndOperations.addFirst("0");
        }
//        System.out.println(operandsAndOperations);
        int res = Integer.parseInt(operandsAndOperations.getFirst());
        if (operandsAndOperations.size() > 2) {
            for (int i = 1; i < operandsAndOperations.size(); i += 2) {
                String sign = operandsAndOperations.get(i);
                int num2 = Integer.parseInt(operandsAndOperations.get(i + 1));
                res = mapOperations.get(sign).apply(res, num2);
            }
        }
        return res;
    }

//    public static Integer computeExpressionRightPriority(String str) {
//        // формирование массива операндов и операторов
//        List<String> operandsAndOperations = new LinkedList<>();
//        String regex = "(\\d+|[-+*/])"; // целое число или оператор
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(str);
//        while (matcher.find()) {
//            operandsAndOperations.add(matcher.group());
//        }
//
//        // обработка массива
//        int res = 0;
//        ListIterator<String> opIter = operandsAndOperations.listIterator();
//        while (opIter.hasNext()) {
//            String value = opIter.next();
//            if (value.equals("*") || value.equals("/")) {
//                System.out.println(value);
//                int rightNum = Integer.parseInt(opIter.next());
//                System.out.println(rightNum);
//                opIter.previous();
//                opIter.previous();
//                int leftNum = Integer.parseInt(opIter.previous());
//                System.out.println(leftNum);
//                res = mapOperations.
//            }
//        }
//        System.out.println(operandsAndOperations);
//        return res;
//    }
}