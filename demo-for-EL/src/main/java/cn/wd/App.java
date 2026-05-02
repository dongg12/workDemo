package cn.wd;

import cn.hutool.core.util.BooleanUtil;
import cn.wd.entity.Monitor;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

/**
 * Hello world!
 *
 */
public class App {
    // 测试
    public static void main(String[] args) {
        String str = "#monitor.cpu > 50 && #monitor.memory > 50";
        Monitor monitor = new Monitor();
        monitor.setApplicationName("服务1");
        monitor.setCpu(51);
        monitor.setMemory(51);

        // 放到上下文中
        StandardEvaluationContext context = new StandardEvaluationContext();
        context.setVariable("monitor",monitor);

        // EL表达式解析器
        SpelExpressionParser parser = new SpelExpressionParser();

        Expression expression = parser.parseExpression(str);
        Boolean value = expression.getValue(context, Boolean.class);
        if (BooleanUtil.isTrue(value)){
            System.out.println("服务1异常");
        }else {
            System.out.println("服务1正常");
        }
    }
}
