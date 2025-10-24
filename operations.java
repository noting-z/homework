package operations;

import java.util.Random;
import java.util.Scanner;
import java.util.Stack;

public class operations {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		// 用户输入题目数量、运算符个数
		System.out.print("请输入题目数量（1-100）：");
		int numQuestions = scanner.nextInt();
		System.out.print("请输入运算符数量（1-3）：");
		int numOperators = scanner.nextInt();
		question(scanner, random, numQuestions, numOperators);
	}

	// 开始生成题目
	public static boolean question(Scanner scanner, Random random, int numQuestions, int numOperators) {
		if (numQuestions < 1 || numQuestions > 100 || numOperators < 1 || numOperators > 3) {
			System.out.println("输出无效");
			return false;
		}
		// 统计回答正确数量
		int count = 0;
		// 开始生成题目
		for (int i = 0; i < numQuestions; i++) {
			String question;
			int result;

			question = getQuestion(random, numOperators);
			result = calculate(question);
			if (result < 0) {
				i--;
				continue;
			}
			// 用户计算
			System.out.print("题目" + (i + 1) + ": " + question + "=");
			int use = scanner.nextInt();
			if (result == use) {
				count++;
			} else {
				System.out.println("错误，正确结果是：" + result);
			}
		}
		// 计算正确率
		double accuracy = (double) count / numQuestions * 100;
		System.out.printf("\n答题完成！正确率：%.2f%%\n", accuracy);
		return true;
	}

	// 生成单个题目
	public static String getQuestion(Random random, int numOperators) {
		String question = "";
		String operators = "+-*/";
		int num = random.nextInt(101);
		question += num;
		for (int j = 0; j < numOperators; j++) {
			int x = random.nextInt(4);
			char operator = operators.charAt(x);
			question += operator;
			int y = random.nextInt(101);

			// 确保除数不为0且能整除
			if (operator == '/') {

				while (y == 0 || num % y != 0) {
					y = random.nextInt(101);
				}
				num = num / y;
			} else
				num = y;
			question += y;
		}
		return question.toString();
	}

	// 计算结果
	/*
	 * 使用双栈法计算表达式： 1. 数字栈存储操作数 2. 运算符栈存储运算符 3. 根据优先级决定计算顺序
	 */
	public static int calculate(String question) {
		Stack<Integer> numStack = new Stack<>();
		Stack<Character> operatorStack = new Stack<>();
		int n = question.length();
		int result;
		for (int i = 0; i < n; i++) {
			char c = question.charAt(i);
			if (Character.isDigit(c)) {
				int x = 0;
				// 判断数字位数
				while (i < n && Character.isDigit(question.charAt(i))) {
					x = x * 10 + (question.charAt(i) - '0');
					i++;
				}
				numStack.push(x);
				i--;
			} else {
				while (!operatorStack.isEmpty() && priority(c) <= priority(operatorStack.peek())) {
					result = cal(numStack, operatorStack);
					numStack.push(result);
				}
				operatorStack.push(c);
			}
		}
		while (!operatorStack.isEmpty()) {
			result = cal(numStack, operatorStack);
			numStack.push(result);
		}
		result = numStack.pop();
		return result;
	}

	// 判断优先级
	public static int priority(char c) {
		if (c == '-' || c == '+')
			return 1;
		if (c == '/' || c == '*')
			return 2;
		return -1;
	}

	// 计算过程
	protected static int cal(Stack<Integer> numStack, Stack<Character> operatorStack) {
		int a, b, result = 0;
		char c;
		b = numStack.pop();
		a = numStack.pop();
		c = operatorStack.pop();
		switch (c) {
		case '+':
			result = a + b;
			break;
		case '-':
			result = a - b;
			break;
		case '*':
			result = a * b;
			break;
		case '/':
			if (b == 0) {
				throw new IllegalArgumentException("除数不能为零");
			}
			result = a / b;
			break;
		}
		return result;
	}
}