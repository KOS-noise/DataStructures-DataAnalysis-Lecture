import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * 중위 표기법 수식을 후위 표기법으로 변환하는 클래스.
 * 힌트에 따라 ISP/ICP 우선순위 로직을 적용.
 */
class PostFixConverter {
    private String infix;
    private Stack<Character> stack = new Stack<Character>();
    private List<String> postfix = new ArrayList<String>();

    public PostFixConverter(String expression) {
        infix = expression;
        convertExpression();
    }

    private void convertExpression() {
        StringBuilder temp = new StringBuilder();

        for (int i = 0; i != infix.length(); ++i) {
            char currentChar = infix.charAt(i);

            // 공백은 무시하고 다음 문자로 넘어감
            if (Character.isWhitespace(currentChar)) {
                continue;
            }

            // 숫자인 경우 처리
            if (Character.isDigit(currentChar)) {
                temp.append(currentChar);
                while ((i + 1) != infix.length()
                        && (Character.isDigit(infix.charAt(i + 1)) || infix.charAt(i + 1) == '.')) {
                    temp.append(infix.charAt(++i));
                }
                postfix.add(temp.toString());
                temp.setLength(0); // StringBuilder 초기화
            } 
            // 연산자인 경우 처리
            else {
                inputToStack(currentChar);
            }
        }
        clearStack();
    }

    private void inputToStack(char input) {
        if (stack.isEmpty() || input == '(') {
            stack.push(input);
        } else if (input == ')') {
            while (!stack.peek().equals('(')) {
                postfix.add(stack.pop().toString());
            }
            stack.pop(); // '(' 제거
        } else {
            // ISP와 ICP를 비교하여 연산자 처리
            // 스택 상단 연산자의 ISP가 들어올 연산자의 ICP보다 크거나 같으면 pop
            while (!stack.isEmpty() && !stack.peek().equals('(') && getISP(stack.peek()) > getICP(input)) {
                postfix.add(stack.pop().toString());
            }
            stack.push(input);
        }
    }

    // In-Stack Priority (스택 내부 우선순위)
    private int getISP(char op) {
        switch (op) {
            case '^':
                return 14; // 우결합을 위해 ICP보다 낮게 설정
            case '*':
            case '/':
                return 13;
            case '+':
            case '-':
                return 12;
            case '(':
                return 0;
            default:
                return 0;
        }
    }

    // In-Coming Priority (스택 진입 우선순위)
    private int getICP(char op) {
        switch (op) {
            case '(':
                return 20;
            case '^':
                return 15; // 우결합을 위해 ISP보다 높게 설정
            case '*':
            case '/':
                return 13;
            case '+':
            case '-':
                return 12;
            default:
                return 0;
        }
    }

    private void clearStack() {
        while (!stack.isEmpty()) {
            postfix.add(stack.pop().toString());
        }
    }

    public void printExpression() {
        for (String str : postfix) {
            System.out.print(str + ' ');
        }
    }

    public List<String> getPostfixAsList() {
        return postfix;
    }
}

/**
 * 후위 표기법 수식을 계산하는 클래스.
 * 거듭제곱(^) 연산 기능을 포함.
 */
class PostFixCalculator {
    private List<String> expression = new ArrayList<String>();
    private Stack<Double> stack = new Stack<Double>();

    public PostFixCalculator(List<String> postfix) {
        expression = postfix;
    }

    public double result() {
        for (String token : expression) {
            // 첫 글자가 숫자이면 피연산자로 간주
            if (Character.isDigit(token.charAt(0))) {
                stack.push(Double.parseDouble(token));
            } else {
                double tempResult = 0;
                double val2 = stack.pop(); // 지수
                double val1 = stack.pop(); // 밑

                switch (token) {
                    case "+":
                        tempResult = val1 + val2;
                        break;
                    case "-":
                        tempResult = val1 - val2;
                        break;
                    case "*":
                        tempResult = val1 * val2;
                        break;
                    case "/":
                        tempResult = val1 / val2;
                        break;
                    case "^":
                        tempResult = Math.pow(val1, val2);
                        break;
                }
                stack.push(tempResult);
            }
        }
        return stack.pop();
    }
}

public class ConsoleCalc {

    public static void main(String[] args) throws IOException {
        String expression;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter expression: ");
        expression = br.readLine();

        PostFixConverter pc = new PostFixConverter(expression);
        System.out.print("Postfix: ");
        pc.printExpression();

        PostFixCalculator calc = new PostFixCalculator(pc.getPostfixAsList());
        System.out.println();
        System.out.println("Result: " + calc.result());
    }
}