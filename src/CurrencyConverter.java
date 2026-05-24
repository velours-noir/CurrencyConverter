import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.io.*;
import java.net.*;
import java.text.DecimalFormat;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import java.util.regex.*;
import java.util.stream.*;

public class CurrencyConverter extends JFrame {

    // ─── Palette ────────────────────────────────────────────────────────────
    private static final Color BG        = new Color(0x0D1117);
    private static final Color CARD      = new Color(0x161B22);
    private static final Color CARD2     = new Color(0x1C2333);
    private static final Color INPUT_BG  = new Color(0x21262D);
    private static final Color ACCENT    = new Color(0x238636);
    private static final Color ACCENT_H  = new Color(0x2EA043);
    private static final Color TEXT      = new Color(0xE6EDF3);
    private static final Color SUBTEXT   = new Color(0x8B949E);
    private static final Color SUCCESS   = new Color(0x3FB950);
    private static final Color BORDER    = new Color(0x30363D);
    private static final Color SWAP_BG   = new Color(0x1F2937);
    private static final Color SWAP_H    = new Color(0x2D3B4E);
    private static final Color DANGER    = new Color(0xF85149);
    private static final Color WARN      = new Color(0xD29922);

    // ─── Currency Names ──────────────────────────────────────────────────────
    private static final Map<String, String> NAMES = new LinkedHashMap<>();

    static {
        String[][] data = {
            {"USD","US Dollar"},{"EUR","Euro"},{"GBP","British Pound"},
            {"JPY","Japanese Yen"},{"CHF","Swiss Franc"},{"CAD","Canadian Dollar"},
            {"AUD","Australian Dollar"},{"CNY","Chinese Yuan"},{"HKD","Hong Kong Dollar"},
            {"NZD","New Zealand Dollar"},{"SEK","Swedish Krona"},{"NOK","Norwegian Krone"},
            {"DKK","Danish Krone"},{"SGD","Singapore Dollar"},{"MXN","Mexican Peso"},
            {"BRL","Brazilian Real"},{"INR","Indian Rupee"},{"RUB","Russian Ruble"},
            {"ZAR","South African Rand"},{"TRY","Turkish Lira"},{"KRW","South Korean Won"},
            {"IDR","Indonesian Rupiah"},{"MYR","Malaysian Ringgit"},{"PHP","Philippine Peso"},
            {"THB","Thai Baht"},{"PLN","Polish Zloty"},{"HUF","Hungarian Forint"},
            {"CZK","Czech Koruna"},{"ILS","Israeli Shekel"},{"AED","UAE Dirham"},
            {"SAR","Saudi Riyal"},{"QAR","Qatari Riyal"},{"KWD","Kuwaiti Dinar"},
            {"BHD","Bahraini Dinar"},{"OMR","Omani Rial"},{"JOD","Jordanian Dinar"},
            {"EGP","Egyptian Pound"},{"NGN","Nigerian Naira"},{"GHS","Ghanaian Cedi"},
            {"KES","Kenyan Shilling"},{"TZS","Tanzanian Shilling"},{"UGX","Ugandan Shilling"},
            {"ETB","Ethiopian Birr"},{"MAD","Moroccan Dirham"},{"TND","Tunisian Dinar"},
            {"DZD","Algerian Dinar"},{"PKR","Pakistani Rupee"},{"BDT","Bangladeshi Taka"},
            {"LKR","Sri Lankan Rupee"},{"NPR","Nepalese Rupee"},{"MMK","Myanmar Kyat"},
            {"VND","Vietnamese Dong"},{"TWD","Taiwan Dollar"},{"KHR","Cambodian Riel"},
            {"AMD","Armenian Dram"},{"GEL","Georgian Lari"},{"AZN","Azerbaijani Manat"},
            {"KZT","Kazakhstani Tenge"},{"UZS","Uzbekistani Som"},{"MNT","Mongolian Tugrik"},
            {"RON","Romanian Leu"},{"BGN","Bulgarian Lev"},{"RSD","Serbian Dinar"},
            {"HRK","Croatian Kuna"},{"BAM","Bosnian Mark"},{"MKD","Macedonian Denar"},
            {"ALL","Albanian Lek"},{"ISK","Icelandic Krona"},{"UAH","Ukrainian Hryvnia"},
            {"BYN","Belarusian Ruble"},{"MDL","Moldovan Leu"},{"CLP","Chilean Peso"},
            {"COP","Colombian Peso"},{"PEN","Peruvian Sol"},{"ARS","Argentine Peso"},
            {"BOB","Bolivian Boliviano"},{"PYG","Paraguayan Guarani"},{"UYU","Uruguayan Peso"},
            {"GTQ","Guatemalan Quetzal"},{"HNL","Honduran Lempira"},{"NIO","Nicaraguan Cordoba"},
            {"CRC","Costa Rican Colon"},{"DOP","Dominican Peso"},{"JMD","Jamaican Dollar"},
            {"TTD","Trinidad & Tobago Dollar"},{"XCD","East Caribbean Dollar"},
            {"CUP","Cuban Peso"},{"AWG","Aruban Florin"},{"SZL","Swazi Lilangeni"},
            {"LSL","Lesotho Loti"},{"MWK","Malawian Kwacha"},{"ZMW","Zambian Kwacha"},
            {"MZN","Mozambican Metical"},{"BWP","Botswanan Pula"},{"NAD","Namibian Dollar"},
            {"MUR","Mauritian Rupee"},{"SCR","Seychellois Rupee"},{"MGA","Malagasy Ariary"},
            {"RWF","Rwandan Franc"},{"BIF","Burundian Franc"},{"DJF","Djiboutian Franc"},
            {"KMF","Comorian Franc"},{"XOF","West African CFA Franc"},{"XAF","Central African CFA Franc"},
            {"XPF","CFP Franc"},{"IQD","Iraqi Dinar"},{"YER","Yemeni Rial"},
            {"AFN","Afghan Afghani"},{"PGK","Papua New Guinean Kina"},{"FJD","Fijian Dollar"},
            {"WST","Samoan Tala"},{"TOP","Tongan Paanga"},{"VUV","Vanuatu Vatu"},
            {"SBD","Solomon Islands Dollar"},{"BND","Brunei Dollar"},{"MOP","Macanese Pataca"},
            {"TMT","Turkmenistani Manat"},{"TJS","Tajikistani Somoni"},{"KGS","Kyrgyzstani Som"},
            {"LBP","Lebanese Pound"},{"SYP","Syrian Pound"},{"MVR","Maldivian Rufiyaa"},
            {"BTN","Bhutanese Ngultrum"},{"LAK","Lao Kip"},{"MNT","Mongolian Tugrik"},
            {"CVE","Cape Verdean Escudo"},{"GMD","Gambian Dalasi"},{"GNF","Guinean Franc"},
            {"SLL","Sierra Leonean Leone"},{"LRD","Liberian Dollar"},{"SDG","Sudanese Pound"},
            {"CDF","Congolese Franc"},{"AOA","Angolan Kwanza"},{"SSP","South Sudanese Pound"},
            {"SOS","Somali Shilling"},{"ERN","Eritrean Nakfa"},{"HTG","Haitian Gourde"},
            {"MRU","Mauritanian Ouguiya"}
        };
        for (String[] row : data) NAMES.put(row[0], row[1]);
    }

    private static final String[] POPULAR = {
        "USD","EUR","GBP","JPY","CHF","CAD","AUD","CNY","KRW","INR","BRL","SGD"
    };

    private static final String API_URL = "https://open.er-api.com/v6/latest/USD";

    // ─── State ───────────────────────────────────────────────────────────────
    private volatile Map<String, Double> rates = new LinkedHashMap<>();
    private boolean loading = false;

    // ─── Components ──────────────────────────────────────────────────────────
    private SearchableComboBox fromCombo;
    private SearchableComboBox toCombo;
    private JTextField amountField;
    private JLabel resultLabel;
    private JLabel rateLabel;
    private JLabel statusDot;
    private JLabel statusLabel;
    private JLabel updatedLabel;
    private JPanel popularGrid;
    private RoundedButton refreshBtn;
    private RoundedButton swapBtn;
    private RoundedButton copyBtn;

    public CurrencyConverter() {
        super("Currency Converter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(580, 640));
        setSize(640, 820);
        setLocationRelativeTo(null);

        applyLookAndFeel();
        buildUI();
        pack();
        setSize(640, 820);
        setLocationRelativeTo(null);
        setVisible(true);

        fetchRates();

        ScheduledExecutorService sched = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "rate-refresher");
            t.setDaemon(true);
            return t;
        });
        sched.scheduleAtFixedRate(this::fetchRates, 1, 1, TimeUnit.HOURS);
    }

    // ─── Look & Feel ─────────────────────────────────────────────────────────
    private void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        UIManager.put("ScrollBar.background", BG);
        UIManager.put("ScrollBar.thumb",      BORDER);
        UIManager.put("ScrollBar.track",      BG);
        UIManager.put("ScrollPane.background", BG);
    }

    // ─── UI Construction ─────────────────────────────────────────────────────
    private void buildUI() {
        JPanel root = gradientPanel();
        root.setLayout(new BorderLayout());
        root.setBorder(new EmptyBorder(0, 0, 0, 0));

        JScrollPane scroll = new JScrollPane(buildCenter());
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        root.add(buildTopBar(), BorderLayout.NORTH);
        root.add(scroll, BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);

        setContentPane(root);

        getRootPane().registerKeyboardAction(
            e -> fetchRates(),
            KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );
        getRootPane().registerKeyboardAction(
            e -> swapCurrencies(),
            KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }

    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(0x0D1117, true));
        bar.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, BORDER),
            new EmptyBorder(16, 24, 16, 24)
        ));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        left.setOpaque(false);

        JLabel icon = new JLabel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = setup(g);
                g2.setColor(ACCENT);
                g2.fillRoundRect(0, 0, 36, 36, 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 18));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("$", (36 - fm.stringWidth("$")) / 2, (36 + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
        icon.setPreferredSize(new Dimension(36, 36));

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);
        titles.setBorder(new EmptyBorder(0, 12, 0, 0));

        JLabel title = lbl("Currency Converter", TEXT, 18, Font.BOLD);
        JLabel sub   = lbl("Live exchange rates  ·  160+ currencies", SUBTEXT, 11, Font.PLAIN);
        titles.add(title);
        titles.add(sub);

        left.add(icon);
        left.add(titles);

        refreshBtn = new RoundedButton("↻  Refresh  (Ctrl+R)", ACCENT, ACCENT_H, 8);
        refreshBtn.addActionListener(e -> fetchRates());

        bar.add(left, BorderLayout.WEST);
        bar.add(refreshBtn, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildCenter() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 24, 20, 24));

        panel.add(buildConverterCard());
        panel.add(vgap(16));
        panel.add(buildPopularCard());
        panel.add(vgap(8));

        return panel;
    }

    private RoundedPanel buildConverterCard() {
        RoundedPanel card = new RoundedPanel(12, CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            new EmptyBorder(24, 24, 24, 24)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        card.setAlignmentX(LEFT_ALIGNMENT);

        // ── Amount ──
        JLabel amtLabel = lbl("AMOUNT", SUBTEXT, 11, Font.BOLD);
        amtLabel.setAlignmentX(LEFT_ALIGNMENT);
        amtLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        card.add(amtLabel);

        amountField = new JTextField("1");
        amountField.setFont(new Font("Monospaced", Font.BOLD, 26));
        amountField.setBackground(INPUT_BG);
        amountField.setForeground(TEXT);
        amountField.setCaretColor(TEXT);
        amountField.setSelectionColor(ACCENT);
        amountField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            new EmptyBorder(12, 16, 12, 16)
        ));
        amountField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        amountField.setAlignmentX(LEFT_ALIGNMENT);
        amountField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { convert(); }
            public void removeUpdate(DocumentEvent e)  { convert(); }
            public void changedUpdate(DocumentEvent e) { convert(); }
        });
        card.add(amountField);
        card.add(vgap(16));

        // ── From / Swap / To ──
        JPanel currRow = new JPanel(new GridBagLayout());
        currRow.setOpaque(false);
        currRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        currRow.setAlignmentX(LEFT_ALIGNMENT);

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.BOTH;
        g.weighty = 1.0;

        List<String> initialCurrencies = new ArrayList<>(NAMES.keySet());

        fromCombo = new SearchableComboBox(initialCurrencies);
        fromCombo.setSelectedItem("USD");
        fromCombo.setOnChange(() -> convert());
        JPanel fromPanel = labeledCombo("FROM", fromCombo);

        toCombo = new SearchableComboBox(initialCurrencies);
        toCombo.setSelectedItem("EUR");
        toCombo.setOnChange(() -> convert());
        JPanel toPanel = labeledCombo("TO", toCombo);

        swapBtn = new RoundedButton("⇄", SWAP_BG, SWAP_H, 8);
        swapBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        swapBtn.setToolTipText("Swap currencies (Ctrl+S)");
        swapBtn.setPreferredSize(new Dimension(48, 48));
        swapBtn.addActionListener(e -> swapCurrencies());

        JPanel swapWrapper = new JPanel(new BorderLayout());
        swapWrapper.setOpaque(false);
        swapWrapper.add(Box.createVerticalStrut(20), BorderLayout.NORTH);
        swapWrapper.add(swapBtn, BorderLayout.CENTER);

        g.gridx = 0; g.weightx = 1; g.insets = new Insets(0, 0, 0, 8);
        currRow.add(fromPanel, g);
        g.gridx = 1; g.weightx = 0; g.insets = new Insets(0, 0, 0, 8);
        currRow.add(swapWrapper, g);
        g.gridx = 2; g.weightx = 1; g.insets = new Insets(0, 0, 0, 0);
        currRow.add(toPanel, g);

        card.add(currRow);
        card.add(vgap(20));

        // ── Divider ──
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sep);
        card.add(vgap(20));

        // ── Result ──
        JPanel resultRow = new JPanel(new BorderLayout(12, 0));
        resultRow.setOpaque(false);
        resultRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        resultRow.setAlignmentX(LEFT_ALIGNMENT);

        resultLabel = lbl("—", SUCCESS, 34, Font.BOLD);
        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 34));

        copyBtn = new RoundedButton("Copy", INPUT_BG, SWAP_H, 6);
        copyBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        copyBtn.setBorder(new EmptyBorder(6, 12, 6, 12));
        copyBtn.setForeground(SUBTEXT);
        copyBtn.setToolTipText("Copy result to clipboard");
        copyBtn.addActionListener(e -> copyResult());

        JPanel copyWrapper = new JPanel(new BorderLayout());
        copyWrapper.setOpaque(false);
        copyWrapper.add(Box.createVerticalStrut(8), BorderLayout.NORTH);
        copyWrapper.add(copyBtn, BorderLayout.CENTER);

        resultRow.add(resultLabel, BorderLayout.CENTER);
        resultRow.add(copyWrapper, BorderLayout.EAST);
        card.add(resultRow);
        card.add(vgap(6));

        rateLabel = lbl(" ", SUBTEXT, 12, Font.PLAIN);
        rateLabel.setAlignmentX(LEFT_ALIGNMENT);
        card.add(rateLabel);

        return card;
    }

    private RoundedPanel buildPopularCard() {
        RoundedPanel card = new RoundedPanel(12, CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            new EmptyBorder(20, 24, 20, 24)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        card.setAlignmentX(LEFT_ALIGNMENT);

        JLabel title = lbl("POPULAR CURRENCIES", SUBTEXT, 11, Font.BOLD);
        title.setAlignmentX(LEFT_ALIGNMENT);
        title.setBorder(new EmptyBorder(0, 0, 12, 0));
        card.add(title);

        popularGrid = new JPanel(new GridLayout(0, 2, 8, 8));
        popularGrid.setOpaque(false);
        popularGrid.setAlignmentX(LEFT_ALIGNMENT);
        card.add(popularGrid);

        JLabel hint = lbl("Click any currency to set it as target", new Color(0x484F58), 11, Font.PLAIN);
        hint.setAlignmentX(LEFT_ALIGNMENT);
        hint.setBorder(new EmptyBorder(12, 0, 0, 0));
        card.add(hint);

        return card;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout(8, 0));
        bar.setBackground(new Color(0x010409));
        bar.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, BORDER),
            new EmptyBorder(10, 24, 10, 24)
        ));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        left.setOpaque(false);

        statusDot = lbl("●", WARN, 12, Font.PLAIN);
        statusLabel = lbl("Connecting...", SUBTEXT, 12, Font.PLAIN);
        left.add(statusDot);
        left.add(statusLabel);

        updatedLabel = lbl("", new Color(0x484F58), 11, Font.PLAIN);

        bar.add(left, BorderLayout.WEST);
        bar.add(updatedLabel, BorderLayout.EAST);
        return bar;
    }

    // ─── Data Fetching ───────────────────────────────────────────────────────
    private void fetchRates() {
        if (loading) return;
        loading = true;
        SwingUtilities.invokeLater(() -> {
            statusDot.setForeground(WARN);
            statusLabel.setText("Fetching live rates...");
            if (refreshBtn != null) refreshBtn.setEnabled(false);
        });

        new SwingWorker<Map<String, Double>, Void>() {
            @Override
            protected Map<String, Double> doInBackground() throws Exception {
                HttpURLConnection conn = (HttpURLConnection) URI.create(API_URL).toURL().openConnection();
                conn.setConnectTimeout(10_000);
                conn.setReadTimeout(10_000);
                conn.setRequestProperty("User-Agent", "CurrencyConverter/2.0 (github.com)");
                StringBuilder sb = new StringBuilder();
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) sb.append(line);
                }
                return parseRates(sb.toString());
            }

            @Override
            protected void done() {
                loading = false;
                refreshBtn.setEnabled(true);
                try {
                    Map<String, Double> fetched = get();
                    if (fetched.isEmpty()) throw new IOException("Empty response");
                    rates = fetched;

                    List<String> sorted = sortedCurrencies();
                    String fromSel = fromCombo.getSelectedItem();
                    String toSel   = toCombo.getSelectedItem();
                    if (fromSel.isEmpty()) fromSel = "USD";
                    if (toSel.isEmpty())   toSel   = "EUR";

                    fromCombo.setItems(sorted);
                    toCombo.setItems(sorted);
                    fromCombo.setSelectedItem(sorted.contains(fromSel) ? fromSel : "USD");
                    toCombo.setSelectedItem(sorted.contains(toSel) ? toSel : "EUR");

                    convert();
                    statusDot.setForeground(SUCCESS);
                    statusLabel.setForeground(SUBTEXT);
                    statusLabel.setText(rates.size() + " currencies loaded");
                    updatedLabel.setText("Updated " + java.time.LocalTime.now()
                        .format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));

                } catch (Exception ex) {
                    statusDot.setForeground(DANGER);
                    statusLabel.setForeground(DANGER);
                    statusLabel.setText("Failed to fetch rates — using cached fallback");
                    if (rates.isEmpty()) loadFallback();
                    convert();
                }
            }
        }.execute();
    }

    private Map<String, Double> parseRates(String json) {
        Map<String, Double> result = new LinkedHashMap<>();
        int idx = json.indexOf("\"rates\"");
        if (idx == -1) return result;
        int open = json.indexOf('{', idx);
        if (open == -1) return result;
        int close = json.indexOf('}', open);
        if (close == -1) return result;
        String block = json.substring(open + 1, close);
        Matcher m = Pattern.compile("\"([A-Z]{2,5})\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)").matcher(block);
        while (m.find()) result.put(m.group(1), Double.parseDouble(m.group(2)));
        return result;
    }

    private void loadFallback() {
        rates = new LinkedHashMap<>();
        Object[][] approx = {
            {"USD",1.0},{"EUR",0.92},{"GBP",0.79},{"JPY",149.5},{"CHF",0.88},
            {"CAD",1.36},{"AUD",1.53},{"CNY",7.24},{"HKD",7.82},{"NZD",1.63},
            {"SEK",10.42},{"NOK",10.56},{"DKK",6.88},{"SGD",1.34},{"MXN",17.2},
            {"BRL",4.97},{"INR",83.1},{"ZAR",18.6},{"TRY",30.5},{"KRW",1325.0},
            {"PLN",4.0},{"HUF",355.0},{"CZK",22.5},{"ILS",3.7},{"AED",3.67},
            {"SAR",3.75},{"CNY",7.24},{"BDT",110.0},{"PKR",280.0},{"NGN",1550.0}
        };
        for (Object[] row : approx) rates.put((String) row[0], (Double) row[1]);
    }

    // ─── Conversion Logic ────────────────────────────────────────────────────
    private void convert() {
        if (fromCombo == null || toCombo == null || amountField == null) return;
        String from = fromCombo.getSelectedItem();
        String to   = toCombo.getSelectedItem();
        if (from.isEmpty() || to.isEmpty() || rates.isEmpty()) return;

        double amount;
        try {
            String text = amountField.getText().trim().replace(",", ".");
            if (text.isEmpty() || text.equals("-")) {
                resultLabel.setText("—");
                rateLabel.setText(" ");
                refreshPopular();
                return;
            }
            amount = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            resultLabel.setForeground(DANGER);
            resultLabel.setText("Invalid number");
            rateLabel.setText(" ");
            return;
        }

        Double fromRate = rates.get(from);
        Double toRate   = rates.get(to);
        if (fromRate == null || toRate == null) {
            resultLabel.setForeground(DANGER);
            resultLabel.setText("Rate unavailable");
            return;
        }

        double converted = (amount / fromRate) * toRate;
        double unitRate  = toRate / fromRate;

        resultLabel.setForeground(SUCCESS);
        resultLabel.setText(fmt(converted) + "  " + to);
        rateLabel.setText("1 " + from + " = " + fmtRate(unitRate) + " " + to
            + "     1 " + to + " = " + fmtRate(1.0 / unitRate) + " " + from);

        refreshPopular();
    }

    private void refreshPopular() {
        popularGrid.removeAll();
        String from = fromCombo.getSelectedItem();
        if (from.isEmpty()) { popularGrid.revalidate(); popularGrid.repaint(); return; }

        double amount;
        try {
            amount = Double.parseDouble(amountField.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            amount = 1.0;
        }

        Double fromRate = rates.getOrDefault(from, 1.0);
        for (String code : POPULAR) {
            if (!rates.containsKey(code)) continue;
            double toRate    = rates.get(code);
            double converted = (amount / fromRate) * toRate;
            popularGrid.add(popularChip(code, converted, from.equals(code)));
        }
        popularGrid.revalidate();
        popularGrid.repaint();
    }

    private JPanel popularChip(String code, double value, boolean isSelf) {
        RoundedPanel chip = new RoundedPanel(8, isSelf ? new Color(0x1C2333) : CARD2);
        chip.setLayout(new BorderLayout(0, 2));
        chip.setBorder(new EmptyBorder(10, 14, 10, 14));

        JPanel nameCol = new JPanel();
        nameCol.setLayout(new BoxLayout(nameCol, BoxLayout.Y_AXIS));
        nameCol.setOpaque(false);

        JLabel codeLabel = lbl(code, isSelf ? SUBTEXT : TEXT, 13, Font.BOLD);
        JLabel nameLbl   = lbl(NAMES.getOrDefault(code, ""), SUBTEXT, 10, Font.PLAIN);
        nameCol.add(codeLabel);
        nameCol.add(nameLbl);

        JLabel valLabel = isSelf
            ? lbl("—", SUBTEXT, 13, Font.BOLD)
            : lbl(fmt(value), SUCCESS, 13, Font.BOLD);
        valLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        valLabel.setFont(new Font("Monospaced", Font.BOLD, 13));

        chip.add(nameCol, BorderLayout.WEST);
        chip.add(valLabel, BorderLayout.EAST);

        if (!isSelf) {
            chip.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            Color over = new Color(0x2D3B4E);
            chip.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    toCombo.setSelectedItem(code);
                    convert();
                }
                @Override public void mouseEntered(MouseEvent e) { chip.setBackground(over); chip.repaint(); }
                @Override public void mouseExited(MouseEvent e)  { chip.setBackground(CARD2); chip.repaint(); }
            });
        }
        return chip;
    }

    private void swapCurrencies() {
        String f = fromCombo.getSelectedItem();
        String t = toCombo.getSelectedItem();
        fromCombo.setSelectedItem(t);
        toCombo.setSelectedItem(f);
        convert();
    }

    private void copyResult() {
        String text = resultLabel.getText().trim();
        if (!text.isEmpty() && !text.equals("—")) {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(text), null);
            copyBtn.setText("Copied!");
            javax.swing.Timer t = new javax.swing.Timer(1500, e -> copyBtn.setText("Copy"));
            t.setRepeats(false);
            t.start();
        }
    }

    // ─── Formatting ──────────────────────────────────────────────────────────
    private String fmt(double v) {
        if (Double.isInfinite(v) || Double.isNaN(v)) return "—";
        double abs = Math.abs(v);
        if (abs >= 1_000_000)  return new DecimalFormat("#,##0.00").format(v);
        if (abs >= 100)        return new DecimalFormat("#,##0.00").format(v);
        if (abs >= 1)          return new DecimalFormat("#,##0.0000").format(v);
        return new DecimalFormat("#,##0.000000").format(v);
    }

    private String fmtRate(double v) {
        if (Double.isInfinite(v) || Double.isNaN(v)) return "—";
        double abs = Math.abs(v);
        if (abs >= 1000) return new DecimalFormat("#,##0.##").format(v);
        if (abs >= 1)    return new DecimalFormat("0.######").format(v);
        return new DecimalFormat("0.########").format(v);
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────
    private List<String> sortedCurrencies() {
        List<String> ordered = new ArrayList<>(NAMES.keySet());
        rates.keySet().stream()
            .filter(c -> !ordered.contains(c))
            .sorted()
            .forEach(ordered::add);
        return ordered.stream().filter(rates::containsKey).collect(Collectors.toList());
    }

    private JPanel labeledCombo(String labelText, JComponent combo) {
        JPanel p = new JPanel(new BorderLayout(0, 6));
        p.setOpaque(false);
        JLabel lbl = lbl(labelText, SUBTEXT, 11, Font.BOLD);
        p.add(lbl, BorderLayout.NORTH);
        p.add(combo, BorderLayout.CENTER);
        return p;
    }

    private JLabel lbl(String text, Color color, int size, int style) {
        JLabel l = new JLabel(text);
        l.setForeground(color);
        l.setFont(new Font("SansSerif", style, size));
        return l;
    }

    private Component vgap(int h) { return Box.createVerticalStrut(h); }

    private JPanel gradientPanel() {
        return new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = setup(g);
                g2.setPaint(new GradientPaint(0, 0, BG, 0, getHeight(), new Color(0x010409)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
    }

    private static Graphics2D setup(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,  RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING,     RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        return g2;
    }

    // ─── Searchable ComboBox ─────────────────────────────────────────────────
    static class SearchableComboBox extends JPanel {
        private String selected = "";
        private List<String> allItems = new ArrayList<>();
        private final JButton displayBtn;
        private JWindow popup;
        private JTextField searchField;
        private JList<String> resultList;
        private DefaultListModel<String> listModel;
        private Runnable onChange;
        private long lastHideTime = 0;

        SearchableComboBox(List<String> initialItems) {
            this.allItems = new ArrayList<>(initialItems);
            setLayout(new BorderLayout());
            setOpaque(false);
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
            setPreferredSize(new Dimension(150, 46));

            displayBtn = new JButton() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = setup(g);
                    g2.setColor(INPUT_BG);
                    g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                    g2.setColor(BORDER);
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                    // dropdown arrow
                    int ax = getWidth() - 14;
                    int ay = getHeight() / 2 + 1;
                    g2.setColor(SUBTEXT);
                    g2.fillPolygon(new int[]{ax - 4, ax + 4, ax}, new int[]{ay - 3, ay - 3, ay + 3}, 3);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            displayBtn.setOpaque(false);
            displayBtn.setContentAreaFilled(false);
            displayBtn.setBorderPainted(false);
            displayBtn.setFocusPainted(false);
            displayBtn.setHorizontalAlignment(SwingConstants.LEFT);
            displayBtn.setForeground(TEXT);
            displayBtn.setFont(new Font("Monospaced", Font.BOLD, 14));
            displayBtn.setBorder(new EmptyBorder(0, 14, 0, 30));
            displayBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            displayBtn.addActionListener(e -> {
                if (System.currentTimeMillis() - lastHideTime > 150) {
                    showPopup();
                }
            });

            add(displayBtn, BorderLayout.CENTER);
        }

        void setItems(List<String> items) {
            this.allItems = new ArrayList<>(items);
        }

        String getSelectedItem() { return selected; }

        void setSelectedItem(String item) {
            if (item != null) {
                selected = item;
                displayBtn.setText(item);
            }
        }

        void setOnChange(Runnable r) { this.onChange = r; }

        private void showPopup() {
            if (popup == null) buildPopup();

            searchField.setText("");
            filterItems("");

            int idx = allItems.indexOf(selected);
            if (idx >= 0) {
                resultList.setSelectedIndex(idx);
                resultList.ensureIndexIsVisible(idx);
            }

            Point loc = displayBtn.getLocationOnScreen();
            int w = Math.max(displayBtn.getWidth(), 260);
            popup.setLocation(loc.x, loc.y + displayBtn.getHeight() + 1);
            popup.setSize(w, 280);
            popup.setVisible(true);
            SwingUtilities.invokeLater(() -> searchField.requestFocusInWindow());
        }

        private void hidePopup() {
            if (popup != null && popup.isVisible()) {
                popup.setVisible(false);
                lastHideTime = System.currentTimeMillis();
            }
        }

        private void buildPopup() {
            Window owner = SwingUtilities.getWindowAncestor(this);
            popup = new JWindow(owner);

            JPanel content = new JPanel(new BorderLayout());
            content.setBackground(INPUT_BG);
            content.setBorder(BorderFactory.createLineBorder(BORDER, 1));

            // ── Search field ──
            searchField = new JTextField();
            searchField.setBackground(CARD);
            searchField.setForeground(TEXT);
            searchField.setCaretColor(TEXT);
            searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
            searchField.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, BORDER),
                new EmptyBorder(9, 12, 9, 12)
            ));

            // Placeholder hint drawn on the field
            searchField.addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) { searchField.repaint(); }
                @Override public void focusLost(FocusEvent e)   { searchField.repaint(); }
            });

            // Paint placeholder text when empty
            searchField.setUI(new javax.swing.plaf.basic.BasicTextFieldUI() {
                @Override protected void paintSafely(Graphics g) {
                    super.paintSafely(g);
                    if (searchField.getText().isEmpty()) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                        g2.setColor(SUBTEXT);
                        g2.setFont(searchField.getFont().deriveFont(Font.ITALIC));
                        Insets ins = searchField.getInsets();
                        FontMetrics fm = g2.getFontMetrics();
                        g2.drawString("Search by code or name...", ins.left,
                            (searchField.getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                        g2.dispose();
                    }
                }
            });

            searchField.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e)  { filterItems(searchField.getText()); }
                public void removeUpdate(DocumentEvent e)  { filterItems(searchField.getText()); }
                public void changedUpdate(DocumentEvent e) { filterItems(searchField.getText()); }
            });

            searchField.addKeyListener(new KeyAdapter() {
                @Override public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_DOWN:
                            resultList.requestFocusInWindow();
                            if (resultList.getSelectedIndex() < 0 && listModel.size() > 0)
                                resultList.setSelectedIndex(0);
                            resultList.ensureIndexIsVisible(Math.max(0, resultList.getSelectedIndex()));
                            break;
                        case KeyEvent.VK_ENTER:
                            if (listModel.size() > 0) {
                                int i = resultList.getSelectedIndex();
                                selectItem(listModel.getElementAt(i < 0 ? 0 : i));
                            }
                            break;
                        case KeyEvent.VK_ESCAPE:
                            hidePopup();
                            break;
                    }
                }
            });

            // ── Results list ──
            listModel = new DefaultListModel<>();
            resultList = new JList<>(listModel);
            resultList.setBackground(INPUT_BG);
            resultList.setForeground(TEXT);
            resultList.setSelectionBackground(ACCENT);
            resultList.setSelectionForeground(Color.WHITE);
            resultList.setFixedCellHeight(32);
            resultList.setCellRenderer(new DefaultListCellRenderer() {
                @Override public Component getListCellRendererComponent(
                        JList<?> list, Object val, int idx, boolean sel, boolean focus) {
                    super.getListCellRendererComponent(list, val, idx, sel, focus);
                    if (val instanceof String) {
                        String code = (String) val;
                        setText(String.format("%-5s  %s", code, NAMES.getOrDefault(code, "")));
                        setFont(new Font("Monospaced", Font.PLAIN, 13));
                    }
                    setBackground(sel ? ACCENT : INPUT_BG);
                    setForeground(sel ? Color.WHITE : TEXT);
                    setBorder(new EmptyBorder(4, 12, 4, 12));
                    setOpaque(true);
                    return this;
                }
            });

            resultList.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    String val = resultList.getSelectedValue();
                    if (val != null) selectItem(val);
                }
            });

            resultList.addKeyListener(new KeyAdapter() {
                @Override public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_ENTER:
                            String val = resultList.getSelectedValue();
                            if (val != null) selectItem(val);
                            break;
                        case KeyEvent.VK_ESCAPE:
                            hidePopup();
                            break;
                    }
                }
            });

            JScrollPane scroll = new JScrollPane(resultList);
            scroll.setBorder(null);
            scroll.getVerticalScrollBar().setUnitIncrement(16);

            content.add(searchField, BorderLayout.NORTH);
            content.add(scroll, BorderLayout.CENTER);
            popup.add(content);

            popup.addWindowFocusListener(new WindowAdapter() {
                @Override public void windowLostFocus(WindowEvent e) { hidePopup(); }
            });
        }

        private void filterItems(String query) {
            listModel.clear();
            String q = query.trim().toLowerCase();
            if (q.isEmpty()) {
                allItems.forEach(listModel::addElement);
            } else {
                LinkedHashSet<String> seen = new LinkedHashSet<>();
                // Priority: code starts with > name starts with > code contains > name contains
                allItems.stream().filter(c -> c.toLowerCase().startsWith(q)).forEach(seen::add);
                allItems.stream().filter(c -> NAMES.getOrDefault(c, "").toLowerCase().startsWith(q)).forEach(seen::add);
                allItems.stream().filter(c -> c.toLowerCase().contains(q)).forEach(seen::add);
                allItems.stream().filter(c -> NAMES.getOrDefault(c, "").toLowerCase().contains(q)).forEach(seen::add);
                seen.forEach(listModel::addElement);
            }
            if (listModel.size() > 0) {
                resultList.setSelectedIndex(0);
                resultList.ensureIndexIsVisible(0);
            }
        }

        private void selectItem(String code) {
            setSelectedItem(code);
            hidePopup();
            if (onChange != null) onChange.run();
        }
    }

    // ─── Custom Components ───────────────────────────────────────────────────
    static class RoundedPanel extends JPanel {
        private final int arc;
        private Color bg;

        RoundedPanel(int arc, Color bg) {
            this.arc = arc;
            this.bg  = bg;
            setOpaque(false);
        }

        @Override public void setBackground(Color c) { bg = c; repaint(); }
        @Override public Color getBackground()        { return bg; }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = setup(g);
            g2.setColor(bg);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), arc, arc));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class RoundedButton extends JButton {
        private final Color base;
        private final Color hover;
        private final int   arc;
        private boolean over = false;

        RoundedButton(String text, Color base, Color hover, int arc) {
            super(text);
            this.base  = base;
            this.hover = hover;
            this.arc   = arc;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setBorder(new EmptyBorder(8, 16, 8, 16));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { over = true;  repaint(); }
                @Override public void mouseExited(MouseEvent e)  { over = false; repaint(); }
            });
        }

        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = setup(g);
            g2.setColor(isEnabled() ? (over ? hover : base) : new Color(0x21262D));
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), arc, arc));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ─── Entry Point ─────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CurrencyConverter::new);
    }
}
