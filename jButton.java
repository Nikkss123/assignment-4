package ASSIGNMENT4;


import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
public class jButton extends JFrame implements ActionListener
{
/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
JTextField jtf;
JButton jb;
public jButton()
{ setLayout(new FlowLayout());
jtf = new JTextField(15);
add (jtf);
jb = new JButton("Click Me");
jb.addActionListener (this);
add(jb);
setSize(200,200);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setVisible(true);
}
public void actionPerformed(ActionEvent ae)
{
jtf.setText (ae.getActionCommand());
}
}