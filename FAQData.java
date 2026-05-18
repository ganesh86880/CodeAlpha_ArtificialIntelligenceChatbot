import java.util.HashMap;

public class FAQData {

    public static HashMap<String, String> getFAQs() {

        HashMap<String, String> faq = new HashMap<>();

        faq.put("hello", "Hello! How can I help you?");
        faq.put("hi", "Hi! Nice to meet you.");
        faq.put("how are you", "I am fine. Thanks for asking!");
        faq.put("what is ai", "Artificial Intelligence is technology that enables machines to think and learn.");
        faq.put("who are you", "I am an AI Chatbot created in Java.");
        faq.put("what is java", "Java is a programming language used for software development.");
        faq.put("bye", "Goodbye! Have a nice day.");
        faq.put("thank you", "You are welcome!");

        return faq;
    }
}