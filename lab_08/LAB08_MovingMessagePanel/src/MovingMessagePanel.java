import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MovingMessagePanel extends JPanel implements ActionListener, ItemListener, MouseMotionListener{
	JFrame f = new JFrame("My Moving Message Panel");
	JPanel Message = new JPanel();
	JPanel Colorp = new JPanel();
	JPanel Radio = new JPanel();
	JPanel Direction = new JPanel();
	//message
	JLabel md = new JLabel("Message to be displayed");
	JTextField tf = new JTextField(40);
	String text = tf.getText();
	//color
	Color cf = Color.black;
	JLabel bc = new JLabel("Background Color");
	JRadioButton white = new JRadioButton("white");
	JRadioButton black = new JRadioButton("black");
	//radio
	JRadioButton mouse = new JRadioButton("Use Mouse");
	//direction
	JButton l = new JButton("Left");
	JButton r = new JButton("Right");
	JButton u = new JButton("Up");
	JButton d = new JButton("Down");
	int x=0;
	int y=180;
	
	public MovingMessagePanel() {
		f.setLayout(new BorderLayout());
		f.add(this,BorderLayout.CENTER);
		f.add(Message, BorderLayout.NORTH);
		f.add(Colorp, BorderLayout.WEST);
		f.add(Radio, BorderLayout.EAST);
		f.add(Direction, BorderLayout.SOUTH);
		
		this.setBackground(Color.white);
		
		Message.add(md);
		Message.add(tf);
		tf.addActionListener(this);
		
		Colorp.setLayout(new GridLayout(3,1));
		white.addItemListener(this);
		black.addItemListener(this);
		Colorp.add(bc);
		Colorp.add(white);
		Colorp.add(black);
		
		Radio.setLayout(new GridLayout(1,1));
		Radio.add(mouse); 
		mouse.addActionListener(this);
		this.addMouseMotionListener(this);
		
		Direction.add(l); l.addActionListener(this);
		Direction.add(r); r.addActionListener(this);
		Direction.add(u); u.addActionListener(this);
		Direction.add(d); d.addActionListener(this);
		
		f.setSize(900,400);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setFont(new Font("SansSerif", Font.BOLD, 80));
		g.setColor(cf);
		g.drawString(text, x, y);
	}
	public void mouseDragged(MouseEvent e) {
		if(mouse.isSelected()) {
			x = e.getX();
			y = e.getY();
			repaint();
		}
	}
	public void mouseMoved(MouseEvent e) {
	}
	public void itemStateChanged(ItemEvent e) {
		if(e.getSource()==white && e.getStateChange() == 1){
			black.setSelected(false);
			this.setBackground(Color.white); 
			cf = Color.black;
		}
		if (e.getSource()==black && e.getStateChange() == 1){
			white.setSelected(false);
			this.setBackground(Color.black); 
			cf = Color.pink;
		}
		if(e.getSource()==mouse);{
			mouse.setSelected(true);
		}
		repaint();
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == tf) {
			text = e.getActionCommand();
		}
		if (e.getSource() == l) {
			x -= 5;
		}
		if (e.getSource() == r) {
			x += 5;
		}
		if (e.getSource() == u) {
			y -= 5;
		}
		if (e.getSource() == d) {
			y += 5;
		}
		repaint();
	}
}
