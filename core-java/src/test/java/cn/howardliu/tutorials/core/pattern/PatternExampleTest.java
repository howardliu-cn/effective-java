package cn.howardliu.tutorials.core.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.junit.jupiter.api.Test;

/**
 * @author 看山 howarldiu.cn <a href="mailto:howardliu1988@163.com">Howard Liu</a>
 * Created on 2025-01-17
 */
public class PatternExampleTest {
    @Test
    void givenHtmlContentWithBoldTags_whenUsingPatternMatcherClasses_thenExtractText() {
        // 定义包含 <b> 标签的 HTML 内容
        final String htmlContent =
                "<div>This is a <b>howardliu.cn</b> article for <b>extracting text</b> from HTML tags.</div>";
        // 指定要提取文本的标签名称为 "b"
        final String tagName = "b";
        // 构建正则表达式模式字符串，用于匹配 <b> 标签内的文本
        final String patternString = "<" + tagName + ">(.*?)</" + tagName + ">";
        // 编译正则表达式模式
        final Pattern pattern = Pattern.compile(patternString);
        // 创建 Matcher 对象，用于在 HTML 内容中查找匹配项
        final Matcher matcher = pattern.matcher(htmlContent);

        // 用于存储提取的文本的列表
        final List<String> extractedTexts = new ArrayList<>();
        // 遍历所有匹配项，并将提取的文本添加到列表中
        while (matcher.find()) {
            extractedTexts.add(matcher.group(1));
        }

        // 断言验证提取的文本是否正确
        assertEquals("howardliu.cn", extractedTexts.get(0));
        assertEquals("extracting text", extractedTexts.get(1));
    }


    @Test
    void givenHtmlContentWithNestedParagraphTags_thenExtractAllTextsFromHtmlTag() {
// 定义包含嵌套段落标签的 HTML 内容
final String htmlContent =
        "<div>This is a <p>multiline\nparagraph <strong>with nested</strong> content</p> and <p>line "
                + "breaks</p>.</div>";

// 使用 JSoup 的 parse 方法将 HTML 内容解析为 Document 对象
final Document doc = Jsoup.parse(htmlContent);
// 选择文档中所有的 <p> 元素
final Elements paragraphElements = doc.select("p");

// 用于存储提取的文本的列表
final List<String> extractedTexts = new ArrayList<>();
// 遍历所有 <p> 元素，提取文本内容并添加到列表中
for (Element paragraphElement : paragraphElements) {
    final String extractedText = paragraphElement.text();
    extractedTexts.add(extractedText);
}

// 断言验证提取的文本数量和内容是否正确
assertEquals(2, extractedTexts.size());
assertEquals("multiline paragraph with nested content", extractedTexts.get(0));
assertEquals("line breaks", extractedTexts.get(1));
    }
}
