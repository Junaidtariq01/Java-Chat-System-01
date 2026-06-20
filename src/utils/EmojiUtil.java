package utils;

public class EmojiUtil {

    public static String convert(String text){

        text = text.replace(":smile:", "😄");
        text = text.replace(":sad:", "😢");
        text = text.replace(":heart:", "❤️");
        text = text.replace(":fire:", "🔥");
        text = text.replace(":thumbsup:", "👍");
        text = text.replace(":laugh:", "😂");
        text = text.replace(":cool:", "😎");
        text = text.replace(":star:", "⭐");

        return text;
    }
}