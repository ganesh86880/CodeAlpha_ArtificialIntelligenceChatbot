import java.util.HashMap;

public class ChatbotLogic {

    private HashMap<String, String> faq;

    public ChatbotLogic() {

        faq = FAQData.getFAQs();
    }

    public String getResponse(String userMessage) {

        userMessage = userMessage.toLowerCase();

        for (String keyword : faq.keySet()) {

            if (userMessage.contains(keyword)) {

                return faq.get(keyword);
            }
        }

        return "Sorry, I don't understand that. Please ask another question.";
    }
}