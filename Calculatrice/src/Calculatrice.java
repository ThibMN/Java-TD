import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Calculatrice {
    private JPanel panel1;
    private JButton a4Button1;
    private JButton a0Button;
    private JButton a1Button1;
    private JButton a5Button;
    private JButton a6Button;
    private JButton a2Button1;
    private JButton a3Button1;
    private JButton a2Button;
    private JButton a3Button;
    private JButton xButton;
    private JButton button11;
    private JButton button12;
    private JButton a9Button1;
    private JButton a8Button;
    private JButton a7Button;
    private JButton button16;
    private JTextField a0TextField;
    private JButton ACButton;
    private JButton button1; // DEL
    private JButton button2; // %
    private JButton cButton; // C
    private JButton plusMinusButton; // ±
    private JLabel calculationLabel; // Affichage du calcul en cours
    private JButton historyButton; // Bouton flèche pour l'historique
    private JPopupMenu historyPopupMenu; // Menu déroulant de l'historique

    private String currentInput = "0";
    private String operator = "";
    private double firstNumber = 0;
    private boolean isNewNumber = true;
    private boolean hasError = false;
    private List<String> history = new ArrayList<>();
    private boolean isDarkTheme = false;

    public Calculatrice() {
        initializeComponents();
        setupListeners();
        setupKeyboardSupport();
        applyTheme();
    }

    private void initializeComponents() {
        // Initialiser le label de calcul si nécessaire
        if (calculationLabel != null) {
            calculationLabel.setFont(new Font(calculationLabel.getFont().getName(), Font.PLAIN, 10));
            calculationLabel.setHorizontalAlignment(SwingConstants.RIGHT);
            calculationLabel.setForeground(Color.GRAY);
        }
        
        // Initialiser le menu popup d'historique
        historyPopupMenu = new JPopupMenu();
        historyPopupMenu.setPreferredSize(new Dimension(300, 200));
        
        // Configurer le bouton d'historique
        if (historyButton != null) {
            historyButton.setFont(new Font(historyButton.getFont().getName(), Font.PLAIN, 8));
            historyButton.setPreferredSize(new Dimension(20, 20));
            historyButton.setMargin(new Insets(0, 0, 0, 0));
            historyButton.addActionListener(e -> toggleHistoryMenu());
        }
    }

    private void setupListeners() {
        // Boutons chiffres
        a0Button.addActionListener(e -> appendNumber("0"));
        a1Button1.addActionListener(e -> appendNumber("1"));
        a2Button1.addActionListener(e -> appendNumber("2"));
        a3Button1.addActionListener(e -> appendNumber("3"));
        a4Button1.addActionListener(e -> appendNumber("4"));
        a5Button.addActionListener(e -> appendNumber("5"));
        a6Button.addActionListener(e -> appendNumber("6"));
        a7Button.addActionListener(e -> appendNumber("7"));
        a8Button.addActionListener(e -> appendNumber("8"));
        a9Button1.addActionListener(e -> appendNumber("9"));

        // Point décimal
        a2Button.addActionListener(e -> appendDecimal());

        // Opérateurs
        button12.addActionListener(e -> setOperator("+"));
        button11.addActionListener(e -> setOperator("-"));
        xButton.addActionListener(e -> setOperator("*"));
        button16.addActionListener(e -> setOperator("/"));

        // Égal
        a3Button.addActionListener(e -> calculate());

        // AC (All Clear) - Remet tout à zéro
        ACButton.addActionListener(e -> allClear());

        // C (Clear) - Efface seulement l'affichage actuel
        cButton.addActionListener(e -> clear());

        // DEL - Supprime le dernier caractère
        button1.addActionListener(e -> deleteLastChar());

        // % - Pourcentage
        button2.addActionListener(e -> percentage());

        // ± - Inversion du signe
        plusMinusButton.addActionListener(e -> toggleSign());
    }

    private void setupKeyboardSupport() {
        a0TextField.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char key = e.getKeyChar();
                if (key >= '0' && key <= '9') {
                    appendNumber(String.valueOf(key));
                } else if (key == '.') {
                    appendDecimal();
                } else if (key == '+') {
                    setOperator("+");
                } else if (key == '-') {
                    setOperator("-");
                } else if (key == '*') {
                    setOperator("*");
                } else if (key == 'x') {
                    setOperator("*");
                } else if (key == '/') {
                    e.consume();
                    setOperator("/");
                } else if (key == '=' || key == '\n') {
                    calculate();
                } else if (key == '\b') {
                    deleteLastChar();
                } else if (key == '%') {
                    percentage();
                }
                e.consume();
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    allClear();
                } else if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    clear();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
        a0TextField.setFocusable(true);
    }

    private void appendNumber(String number) {
        if (hasError) {
            clearError();
        }
        if (isNewNumber) {
            currentInput = number;
            isNewNumber = false;
        } else {
            if (currentInput.equals("0")) {
                currentInput = number;
            } else {
                currentInput += number;
            }
        }
        updateDisplay();
    }

    private void appendDecimal() {
        if (hasError) {
            clearError();
        }
        if (isNewNumber) {
            currentInput = "0.";
            isNewNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        updateDisplay();
    }

    private void setOperator(String op) {
        if (hasError) {
            return;
        }
        // Enchaînement automatique des calculs
        if (!operator.isEmpty() && !isNewNumber) {
            calculate();
        }
        try {
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            isNewNumber = true;
            updateCalculationDisplay();
        } catch (NumberFormatException e) {
            showError();
        }
    }

    private void calculate() {
        if (hasError || operator.isEmpty()) {
            return;
        }

        try {
            double secondNumber = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        showError("Division par zéro");
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
            }

            // Ajouter à l'historique
            String displayOp = operator.equals("*") ? "×" : (operator.equals("/") ? "÷" : operator);
            String historyEntry = formatNumber(firstNumber) + " " + displayOp + " " + 
                                 formatNumber(secondNumber) + " = " + formatNumber(result);
            history.add(historyEntry);
            updateHistoryDisplay();

            // Formater le résultat
            currentInput = formatNumber(result);
            operator = "";
            isNewNumber = true;
            updateDisplay();
            calculationLabel.setText("");
        } catch (NumberFormatException e) {
            showError("Erreur de calcul");
        }
    }

    private String formatNumber(double number) {
        DecimalFormat df = new DecimalFormat("#.##########");
        String formatted = df.format(number);
        // Supprimer les zéros inutiles à la fin
        if (formatted.contains(".")) {
            formatted = formatted.replaceAll("0*$", "").replaceAll("\\.$", "");
        }
        return formatted;
    }

    private void allClear() {
        currentInput = "0";
        operator = "";
        firstNumber = 0;
        isNewNumber = true;
        hasError = false;
        enableAllButtons();
        updateDisplay();
        calculationLabel.setText("");
    }

    private void clear() {
        if (hasError) {
            allClear();
            return;
        }
        currentInput = "0";
        isNewNumber = true;
        updateDisplay();
    }

    private void deleteLastChar() {
        if (hasError) {
            clearError();
            return;
        }
        if (currentInput.length() > 1) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
        } else {
            currentInput = "0";
            isNewNumber = true;
        }
        updateDisplay();
    }

    private void percentage() {
        if (hasError) {
            return;
        }
        try {
            double value = Double.parseDouble(currentInput);
            value = value / 100.0;
            currentInput = formatNumber(value);
            isNewNumber = true;
            updateDisplay();
        } catch (NumberFormatException e) {
            showError();
        }
    }

    private void toggleSign() {
        if (hasError) {
            return;
        }
        try {
            double value = Double.parseDouble(currentInput);
            value = -value;
            currentInput = formatNumber(value);
            updateDisplay();
        } catch (NumberFormatException e) {
            showError();
        }
    }

    private void showError() {
        showError("Erreur");
    }

    private void showError(String message) {
        a0TextField.setText(message);
        hasError = true;
        disableAllButtons();
        calculationLabel.setText("");
    }

    private void clearError() {
        hasError = false;
        enableAllButtons();
        allClear();
    }

    private void disableAllButtons() {
        setButtonsEnabled(false);
    }

    private void enableAllButtons() {
        setButtonsEnabled(true);
    }

    private void setButtonsEnabled(boolean enabled) {
        a0Button.setEnabled(enabled);
        a1Button1.setEnabled(enabled);
        a2Button1.setEnabled(enabled);
        a3Button1.setEnabled(enabled);
        a4Button1.setEnabled(enabled);
        a5Button.setEnabled(enabled);
        a6Button.setEnabled(enabled);
        a7Button.setEnabled(enabled);
        a8Button.setEnabled(enabled);
        a9Button1.setEnabled(enabled);
        a2Button.setEnabled(enabled);
        a3Button.setEnabled(enabled);
        xButton.setEnabled(enabled);
        button11.setEnabled(enabled);
        button12.setEnabled(enabled);
        button16.setEnabled(enabled);
        button1.setEnabled(enabled);
        button2.setEnabled(enabled);
        plusMinusButton.setEnabled(enabled);
        cButton.setEnabled(enabled);
    }

    private void updateDisplay() {
        a0TextField.setText(currentInput);
        updateCalculationDisplay();
    }

    private void updateCalculationDisplay() {
        if (hasError) {
            calculationLabel.setText("");
            return;
        }
        
        if (!operator.isEmpty()) {
            // Afficher "premierNombre opérateur" ou "premierNombre opérateur nombreActuel"
            String displayOp = operator.equals("*") ? "×" : (operator.equals("/") ? "÷" : operator);
            if (isNewNumber) {
                // On attend le second nombre
                calculationLabel.setText(formatNumber(firstNumber) + " " + displayOp + " ");
            } else {
                // On affiche le calcul complet
                calculationLabel.setText(formatNumber(firstNumber) + " " + displayOp + " " + currentInput);
            }
        } else {
            // Pas d'opérateur, on n'affiche rien ou juste le nombre actuel
            calculationLabel.setText("");
        }
    }

    private void updateHistoryDisplay() {
        // L'historique est mis à jour dans le popup menu
        updateHistoryPopupMenu();
    }
    
    private void updateHistoryPopupMenu() {
        if (historyPopupMenu == null) {
            return;
        }
        
        historyPopupMenu.removeAll();
        
        if (history.isEmpty()) {
            JMenuItem emptyItem = new JMenuItem("Aucun historique");
            emptyItem.setEnabled(false);
            historyPopupMenu.add(emptyItem);
        } else {
            // Afficher l'historique dans l'ordre inverse (le plus récent en haut)
            List<String> reversedHistory = new ArrayList<>(history);
            Collections.reverse(reversedHistory);
            
            // Limiter à 10 entrées les plus récentes pour éviter un menu trop long
            int maxEntries = Math.min(10, reversedHistory.size());
            for (int i = 0; i < maxEntries; i++) {
                String entry = reversedHistory.get(i);
                JMenuItem menuItem = new JMenuItem(entry);
                menuItem.setFont(new Font(menuItem.getFont().getName(), Font.PLAIN, 11));
                menuItem.addActionListener(e -> {
                    // Récupérer le résultat du calcul sélectionné
                    String result = extractResultFromHistoryEntry(entry);
                    if (result != null) {
                        currentInput = result;
                        isNewNumber = true;
                        operator = "";
                        updateDisplay();
                        historyPopupMenu.setVisible(false);
                    }
                });
                historyPopupMenu.add(menuItem);
            }
        }
    }
    
    private String extractResultFromHistoryEntry(String entry) {
        // Format: "5 + 3 = 8"
        int equalsIndex = entry.lastIndexOf(" = ");
        if (equalsIndex != -1) {
            return entry.substring(equalsIndex + 3).trim();
        }
        return null;
    }
    
    private void toggleHistoryMenu() {
        if (historyPopupMenu == null || historyButton == null) {
            return;
        }
        
        updateHistoryPopupMenu();
        
        // Si le menu est déjà visible, le cacher
        if (historyPopupMenu.isVisible()) {
            historyPopupMenu.setVisible(false);
            return;
        }
        
        // Positionner le menu par-dessus les boutons de la calculatrice
        // On utilise les coordonnées du bouton par rapport au panel principal
        Point buttonLocation = historyButton.getLocation();
        
        // Convertir les coordonnées du bouton vers le panel principal
        SwingUtilities.convertPointToScreen(buttonLocation, historyButton.getParent());
        SwingUtilities.convertPointFromScreen(buttonLocation, panel1);
        
        // Afficher le menu en bas du bouton, aligné à gauche
        // Le menu s'affichera par-dessus les boutons de la calculatrice
        int x = buttonLocation.x;
        int y = buttonLocation.y + historyButton.getHeight() + 2; // Petit espacement
        
        // Afficher le menu avec une taille maximale pour le scroll si nécessaire
        historyPopupMenu.setMaximumSize(new Dimension(350, 250));
        
        // S'assurer que le menu s'affiche par-dessus les boutons
        historyPopupMenu.show(panel1, x, y);
    }

    private void applyTheme() {
        if (isDarkTheme) {
            panel1.setBackground(new Color(45, 45, 45));
            a0TextField.setBackground(new Color(30, 30, 30));
            a0TextField.setForeground(Color.WHITE);
            if (calculationLabel != null) {
                calculationLabel.setForeground(Color.LIGHT_GRAY);
            }
            if (historyPopupMenu != null) {
                historyPopupMenu.setBackground(new Color(60, 60, 60));
            }
        } else {
            panel1.setBackground(UIManager.getColor("Panel.background"));
            a0TextField.setBackground(Color.WHITE);
            a0TextField.setForeground(Color.BLACK);
            if (calculationLabel != null) {
                calculationLabel.setForeground(Color.GRAY);
            }
            if (historyPopupMenu != null) {
                historyPopupMenu.setBackground(UIManager.getColor("Menu.background"));
            }
        }
    }

    public JPanel getPanel() {
        return panel1;
    }

    public List<String> getHistory() {
        return new ArrayList<>(history);
    }

    private void createUIComponents() {
        // Méthode appelée par l'éditeur de formulaire
    }
}
