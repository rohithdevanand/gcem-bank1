package bank.management.system;

import javax.swing.*;
import java.awt.*;

public class AI_Help_UI extends JFrame {

    private JComboBox<String> languageBox;
    private JTextField inputField;
    private JTextArea outputArea;

    private JLabel langLabel, questionLabel, outputLabel;
    private JButton askButton, voiceButton;

    // 7 Quick Question buttons
    private JButton q1, q2, q3, q4, q5, q6, q7;

    public AI_Help_UI() {

        setTitle("AI Assistance");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Font unicodeFont = new Font("Nirmala UI", Font.PLAIN, 15);
        Font labelFont   = new Font("Nirmala UI", Font.BOLD, 14);

        // ---------- Language ----------
        langLabel = new JLabel("Output Language:");
        langLabel.setBounds(30, 20, 200, 25);
        langLabel.setFont(labelFont);
        add(langLabel);

        String[] languages = {"English", "हिंदी", "ಕನ್ನಡ", "தமிழ்"};
        languageBox = new JComboBox<>(languages);
        languageBox.setBounds(180, 20, 150, 25);
        languageBox.setFont(unicodeFont);
        add(languageBox);

        // ---------- Input ----------
        questionLabel = new JLabel("Select a question or type:");
        questionLabel.setBounds(30, 60, 350, 25);
        questionLabel.setFont(labelFont);
        add(questionLabel);

        inputField = new JTextField();
        inputField.setBounds(30, 90, 520, 30);
        inputField.setFont(unicodeFont);
        add(inputField);

        askButton = new JButton("Ask");
        askButton.setBounds(30, 135, 100, 30);
        askButton.setFont(labelFont);
        add(askButton);

        voiceButton = new JButton("🎤 Voice");
        voiceButton.setBounds(150, 135, 200, 30);
        voiceButton.setFont(labelFont);
        add(voiceButton);

        // ---------- Output ----------
        outputLabel = new JLabel("Answer:");
        outputLabel.setBounds(30, 180, 120, 25);
        outputLabel.setFont(labelFont);
        add(outputLabel);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setFont(unicodeFont);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(30, 210, 520, 140);
        add(scrollPane);

        // ---------- Quick Questions ----------
        JLabel quickLabel = new JLabel("Quick Questions:");
        quickLabel.setBounds(30, 360, 200, 25);
        quickLabel.setFont(labelFont);
        add(quickLabel);

        q1 = new JButton(); q2 = new JButton(); q3 = new JButton();
        q4 = new JButton(); q5 = new JButton(); q6 = new JButton(); q7 = new JButton();

        JButton[] all = {q1,q2,q3,q4,q5,q6,q7};
        for (JButton b : all) b.setFont(unicodeFont);

        q1.setBounds(30, 390, 250, 30);
        q2.setBounds(300, 390, 250, 30);
        q3.setBounds(30, 430, 250, 30);
        q4.setBounds(300, 430, 250, 30);
        q5.setBounds(30, 470, 250, 30);
        q6.setBounds(300, 470, 250, 30);
        q7.setBounds(165, 510, 270, 30);

        add(q1); add(q2); add(q3);
        add(q4); add(q5); add(q6); add(q7);

        // Internal keywords
        q1.addActionListener(e -> handleQuick("login"));
        q2.addActionListener(e -> handleQuick("create account"));
        q3.addActionListener(e -> handleQuick("balance"));
        q4.addActionListener(e -> handleQuick("withdraw"));
        q5.addActionListener(e -> handleQuick("deposit"));
        q6.addActionListener(e -> handleQuick("mini"));
        q7.addActionListener(e -> handleQuick("credit"));

        // ---------- Actions ----------
        askButton.addActionListener(e -> processTextQuery());

        voiceButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Voice assistance coming soon.",
                        "Coming Soon",
                        JOptionPane.INFORMATION_MESSAGE)
        );

        languageBox.addActionListener(e -> {
            updateUILabels();
            updateQuickQuestions();
        });

        updateUILabels();
        updateQuickQuestions();

        setVisible(true);
    }

    // ================= Helpers =================

    private void handleQuick(String key) {
        inputField.setText(key);
        processTextQuery();
    }

    private String getLang() {
        String s = (String) languageBox.getSelectedItem();
        if (s.equals("हिंदी")) return "Hindi";
        if (s.equals("ಕನ್ನಡ")) return "Kannada";
        if (s.equals("தமிழ்")) return "Tamil";
        return "English";
    }

    // ================= UI Text =================

    private void updateUILabels() {
        String l = getLang();
        if (l.equals("Hindi")) {
            langLabel.setText("भाषा चुनें:");
            questionLabel.setText("प्रश्न चुनें:");
            askButton.setText("पूछें");
            voiceButton.setText("🎤 जल्द आ रहा है");
            outputLabel.setText("उत्तर:");
        } else if (l.equals("Kannada")) {
            langLabel.setText("ಭಾಷೆ ಆಯ್ಕೆ:");
            questionLabel.setText("ಪ್ರಶ್ನೆಯನ್ನು ಆಯ್ಕೆಮಾಡಿ:");
            askButton.setText("ಕೇಳಿ");
            voiceButton.setText("🎤 ಶೀಘ್ರದಲ್ಲೇ");
            outputLabel.setText("ಉತ್ತರ:");
        } else if (l.equals("Tamil")) {
            langLabel.setText("மொழியை தேர்வு செய்யவும்:");
            questionLabel.setText("கேள்வியை தேர்வு செய்யவும்:");
            askButton.setText("கேள்");
            voiceButton.setText("🎤 விரைவில்");
            outputLabel.setText("பதில்:");
        } else {
            langLabel.setText("Output Language:");
            questionLabel.setText("Select a question or type:");
            askButton.setText("Ask");
            voiceButton.setText("🎤 Voice");
            outputLabel.setText("Answer:");
        }
    }

    private void updateQuickQuestions() {
        String l = getLang();
        if (l.equals("Hindi")) {
            q1.setText("लॉगिन कैसे करें?");
            q2.setText("नया खाता कैसे बनाएं?");
            q3.setText("बैलेंस कैसे देखें?");
            q4.setText("पैसे कैसे निकालें?");
            q5.setText("पैसे कैसे जमा करें?");
            q6.setText("मिनी स्टेटमेंट कैसे देखें?");
            q7.setText("क्रेडिट कैसे लें / देखें?");
        } else if (l.equals("Kannada")) {
            q1.setText("ಲಾಗಿನ್ ಹೇಗೆ ಮಾಡುವುದು?");
            q2.setText("ಹೊಸ ಖಾತೆ ಹೇಗೆ ತೆರೆಯುವುದು?");
            q3.setText("ಬ್ಯಾಲೆನ್ಸ್ ಹೇಗೆ ನೋಡುವುದು?");
            q4.setText("ಹಣವನ್ನು ಹೇಗೆ ತೆಗೆಯುವುದು?");
            q5.setText("ಹಣವನ್ನು ಹೇಗೆ ಜಮೆ ಮಾಡುವುದು?");
            q6.setText("ಮಿನಿ ಸ್ಟೇಟ್ಮೆಂಟ್ ಹೇಗೆ ನೋಡುವುದು?");
            q7.setText("ಕ್ರೆಡಿಟ್ ಹೇಗೆ ಪಡೆಯುವುದು / ನೋಡುವುದು?");
        } else if (l.equals("Tamil")) {
            q1.setText("உள்நுழைவு எப்படி?");
            q2.setText("புதிய கணக்கு எப்படி உருவாக்குவது?");
            q3.setText("பாலன்ஸ் எப்படி பார்க்க?");
            q4.setText("பணம் எப்படி எடுக்க?");
            q5.setText("பணம் எப்படி செலுத்த?");
            q6.setText("மினி ஸ்டேட்மெண்ட் எப்படி பார்க்க?");
            q7.setText("கிரெடிட் எப்படி பெற / பார்க்க?");
        } else {
            q1.setText("How to login?");
            q2.setText("How to create a new account?");
            q3.setText("How to check balance?");
            q4.setText("How to withdraw money?");
            q5.setText("How to deposit money?");
            q6.setText("How to get mini statement?");
            q7.setText("How to take or check credit?");
        }
    }

    // ================= Core Logic =================

    private void processTextQuery() {

        String q = inputField.getText().toLowerCase();
        String l = getLang();
        String res;

        if (q.contains("login")) res = loginHelp(l);
        else if (q.contains("create")) res = registerHelp(l);
        else if (q.contains("balance")) res = balanceHelp(l);
        else if (q.contains("withdraw")) res = withdrawHelp(l);
        else if (q.contains("deposit")) res = depositHelp(l);
        else if (q.contains("mini")) res = miniHelp(l);
        else if (q.contains("credit")) res = creditHelp(l);
        else res = defaultHelp(l);

        outputArea.setText(res);
    }

    // ================= Answers =================

    private String loginHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू पर जाएँ और SIGN IN बटन पर क्लिक करें। कार्ड नंबर और पिन दर्ज करके लॉगिन करें।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿಗೆ ಹೋಗಿ SIGN IN ಬಟನ್ ಒತ್ತಿರಿ. ಕಾರ್ಡ್ ಸಂಖ್ಯೆ ಮತ್ತು ಪಿನ್ ನಮೂದಿಸಿ.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் SIGN IN பொத்தானை அழுத்தி கார்டு எண் மற்றும் பினை உள்ளிடவும்.";
        return "Go to the main menu, click SIGN IN, and enter card number and PIN.";
    }

    private String registerHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य स्क्रीन पर SIGN UP बटन दबाएँ। आवश्यक विवरण भरें और खाता बनाएँ।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಪರದೆಯಲ್ಲಿ SIGN UP ಒತ್ತಿ ಅಗತ್ಯ ವಿವರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ.";
        if (l.equals("Tamil")) return "மெயின் திரையில் SIGN UP பொத்தானை அழுத்தி விவரங்களை நிரப்பவும்.";
        return "From the main screen, click SIGN UP and fill in the details to create an account.";
    }

    private String balanceHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू में BALANCE ENQUIRY पर क्लिक करें। आपका बैलेंस स्क्रीन पर दिखेगा।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿನಲ್ಲಿ BALANCE ENQUIRY ಒತ್ತಿ ಶೇಷವನ್ನು ನೋಡಿ.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் BALANCE ENQUIRY அழுத்தி பாலன்ஸை பார்க்கவும்.";
        return "Go to main menu and click BALANCE ENQUIRY to view balance.";
    }

    private String withdrawHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू से CASH WITHDRAWAL चुनें। राशि दर्ज करें और पुष्टि करें।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿನಲ್ಲಿ CASH WITHDRAWAL ಆಯ್ಕೆ ಮಾಡಿ ಮೊತ್ತ ನಮೂದಿಸಿ.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் CASH WITHDRAWAL தேர்வு செய்து தொகையை உள்ளிடவும்.";
        return "From main menu select CASH WITHDRAWAL, enter amount and confirm.";
    }

    private String depositHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू में DEPOSIT विकल्प चुनें और राशि जमा करें।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿನಲ್ಲಿ DEPOSIT ಆಯ್ಕೆ ಮಾಡಿ ಹಣ ಜಮೆ ಮಾಡಿ.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் DEPOSIT தேர்வு செய்து பணம் செலுத்தவும்.";
        return "Go to main menu, select DEPOSIT and add money.";
    }

    private String miniHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू में MINI STATEMENT पर क्लिक करें। हाल की लेन-देन दिखेंगी।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿನಲ್ಲಿ MINI STATEMENT ಒತ್ತಿ ಇತ್ತೀಚಿನ ವ್ಯವಹಾರಗಳನ್ನು ನೋಡಿ.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் MINI STATEMENT அழுத்தி பரிவர்த்தனைகளை பார்க்கவும்.";
        return "Click MINI STATEMENT from main menu to view recent transactions.";
    }

    private String creditHelp(String l) {
        if (l.equals("Hindi")) return "मुख्य मेनू में CREDIT विकल्प चुनें। यहाँ से आप क्रेडिट ले सकते हैं या विवरण देख सकते हैं।";
        if (l.equals("Kannada")) return "ಮುಖ್ಯ ಮೆನುವಿನಲ್ಲಿ CREDIT ಆಯ್ಕೆ ಮಾಡಿ ಕ್ರೆಡಿಟ್ ಪಡೆಯಬಹುದು ಅಥವಾ ಪರಿಶೀಲಿಸಬಹುದು.";
        if (l.equals("Tamil")) return "மெயின் மெனுவில் CREDIT தேர்வு செய்து கிரெடிட் விவரங்களை பார்க்கலாம்.";
        return "From main menu select CREDIT to take or check credit details.";
    }

    private String defaultHelp(String l) {
        if (l.equals("Hindi")) return "कृपया दिए गए प्रश्नों में से एक चुनें।";
        if (l.equals("Kannada")) return "ದಯವಿಟ್ಟು ಮೇಲಿನ ಪ್ರಶ್ನೆಗಳನ್ನು ಆಯ್ಕೆಮಾಡಿ.";
        if (l.equals("Tamil")) return "மேலே உள்ள கேள்விகளை தேர்வு செய்யவும்.";
        return "Please select a question from above.";
    }
}