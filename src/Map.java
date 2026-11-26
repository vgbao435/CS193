package CS193.src;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import java.awt.Dimension;
import java.awt.Color;
import java.util.ArrayList;

public class Map extends JPanel {
    private ArrayList<Course> courses;
    private ArrayList<JButton> buttons = new ArrayList<>();

    private int BUTTON_HEIGHT = 36;
    private int BUTTON_WIDTH = 90;
    private int MARGIN = 20;
    private int GAP_X = 20;
    private int GAP_Y = 80;
    private int GAP_ROW = 20;
    private int MAX_BUTTON = 11;
    private int numRow3 = 0;
    private int numRow4 = 0;

    private int numButton100Courses = 0;
    private int numButton200Courses = 0;
    private int numButton300Courses = 0;
    private int numButton400Courses = 0;
    private int numButton500Courses = 0;
    private Course course = null;

    public Map(ArrayList<Course> courses) {

        this.courses = courses;
        setLayout(null);
        setBackground(Color.WHITE);

        for (Course c : courses) {
            JButton button = new JButton(c.getCourseCode());
            String courseLevel = getCourseLevel(c.getCourseCode());
            int start_X = 0;
            int start_Y = 0;
            if (courseLevel.equals("1")) {
                numButton100Courses++;
                start_X = 20 + (numButton100Courses - 1) * 90;
                start_Y = 20;
            } else if (courseLevel.equals("2")) {
                numButton200Courses++;
                start_X = 20 + (numButton200Courses - 1) * 90;
                start_Y = 136;
            } else if (courseLevel.equals("3")) {
                numButton300Courses++;
                if (numButton300Courses > 11) {
                    numButton300Courses = 1;
                    numRow3++;
                }
                start_X = 20 + (numButton300Courses - 1) * 90;
                start_Y = 252 + numRow3 * 56;
            } else if (courseLevel.equals("4")) {
                numButton400Courses++;
                if (numButton400Courses > 11) {
                    numButton400Courses = 1;
                    numRow4++;
                }
                start_X = 20 + (numButton400Courses - 1) * 90;
                start_Y = 480 + numRow4 * 56;
            } else {
                numButton500Courses++;
                start_X = 20 + (numButton500Courses - 1) * 90;
                start_Y = 708;
            }

            button.setBounds(start_X, start_Y, BUTTON_WIDTH, BUTTON_HEIGHT);
            add(button);
            buttons.add(button);
            setPreferredSize(new Dimension(MARGIN + 11 * (BUTTON_WIDTH + GAP_X), 764));

            button.addActionListener(e -> {
                JTextArea textArea = new JTextArea(c.toString());
                JScrollPane scrollable = new JScrollPane(textArea);
                scrollable.setPreferredSize(new Dimension(400, 150));
                JOptionPane.showMessageDialog(this, scrollable, c.getCourseCode(), JOptionPane.PLAIN_MESSAGE);
            });
        }
    }

    public String getCourseLevel(String courseCode) {
        String courseInitial = courseCode.substring(0, 2);
        if (courseInitial.equals("CS") || courseInitial.equals("MA") || courseInitial.equals("IE")) {
            return courseCode.substring(2, 3);
        } else if (courseInitial.equals("EC")) {
            return courseCode.substring(3, 4);
        } else {
            return courseCode.substring(4, 5);
        }
    }
}
