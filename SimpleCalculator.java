import java.awt.event.*; 
import javax.swing.*; 
import java.awt.*; 

public class SimpleCalculator extends JFrame implements ActionListener { 

    // create a textfield 
    private JTextField output; 

    //private JButton bd;
    private JButton [] bts = new JButton[2];       //  two buttons .


    // default constrcutor 
    public SimpleCalculator() { 

        // set ouput area
        output = new JTextField(21); 
        output.setPreferredSize(new Dimension(30, 40));
        output.setFont(new Font("Arial", Font.PLAIN, 20));
        output.setHorizontalAlignment(SwingConstants.RIGHT);
        
        // create number buttons and some operators 
        // create a button object
        bts[0] = new JButton("Button0");
        bts[1] = new JButton("Button1");

        // set button size
        bts[0].setPreferredSize(new Dimension(80, 40));
        
        // set font size for button
        bts[0].setFont(new Font("Arial", Font.PLAIN, 20));
    
        // set button background color
        bts[0].setBackground(new Color(204, 204, 204)); 

        // add action listener
        bts[0].addActionListener(this); 
        
        // make light blue color for second button
        bts[1].setContentAreaFilled(false);
        bts[1].setBorderPainted(true);
        bts[1].setOpaque(true);
        bts[1].setForeground(Color.WHITE);
        bts[1].setBackground(new Color(51, 153, 255)); 
       
       // create a panel 
        JPanel p = new JPanel(); 
        p.add(bts[0]);
        p.add(bts[1]);
        p.add(output);
        
        
       // add panel to frame 
       this.add(p); 
        
        // set frame size
        setSize(360, 320); 
    } 

    public void actionPerformed(ActionEvent e) 
    { 
        String s = e.getActionCommand(); 
        System.out.println("Button pressed: " + s);
    } 
} 