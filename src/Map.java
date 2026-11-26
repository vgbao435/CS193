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

    private static final int BUTTON_HEIGHT = 36;
    private static final int BUTTON_WIDTH = 90;
    private static final int MARGIN = 20;
    private static final int GAP_X = 20;
    private static final int GAP_Y = 80;
    private static final int GAP_ROW = 20;
    private static final int NUM_BUTTON = 11;
    private int numRow3 = 0;
    private int numRow4 = 0;

    private int numButton100Courses = 0;
    private int numButton200Courses = 0;
    private int numButton300Courses = 0;
    private int numButton400Courses = 0;
    private int numButton500Courses = 0;

    public Map(ArrayList<Course> courses) {

        this.courses = courses;
        setLayout(null);
        setBackground(Color.WHITE);

        for (Course c : courses) {
            JButton button = new JButton(c.getCourseCode());
            String courseLevel = getCourseLevel(c.getCourseCode());
            int startX = 0;
            int startY = 0;
            if (courseLevel.equals("1")) {
                numButton100Courses++;
                startX = MARGIN + (numButton100Courses - 1) * (BUTTON_WIDTH + GAP_X);
                startY = 20;
            } else if (courseLevel.equals("2")) {
                numButton200Courses++;
                startX = MARGIN + (numButton200Courses - 1) * (BUTTON_WIDTH + GAP_X);
                startY = 136;
            } else if (courseLevel.equals("3")) {
                numButton300Courses++;
                if (numButton300Courses > 11) {
                    numButton300Courses = 1;
                    numRow3++;
                }
                startX = MARGIN + (numButton300Courses - 1) * (BUTTON_WIDTH + GAP_X);
                startY = 252 + numRow3 * (BUTTON_HEIGHT + GAP_ROW);
            } else if (courseLevel.equals("4")) {
                numButton400Courses++;
                if (numButton400Courses > 11) {
                    numButton400Courses = 1;
                    numRow4++;
                }
                startX = MARGIN + (numButton400Courses - 1) * (BUTTON_WIDTH + GAP_X);
                startY = 480 + numRow4 * (BUTTON_HEIGHT + GAP_ROW);
            } else {
                numButton500Courses++;
                startX = MARGIN + (numButton500Courses - 1) * (BUTTON_WIDTH + GAP_X);
                startY = 708;
            }

            button.setBounds(startX, startY, BUTTON_WIDTH, BUTTON_HEIGHT);
            add(button);
            setPreferredSize(new Dimension(MARGIN + NUM_BUTTON * (BUTTON_WIDTH + GAP_X), 764));

            // Whenever a button associated with a course is clicked, the map shows the
            // information about the course.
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
