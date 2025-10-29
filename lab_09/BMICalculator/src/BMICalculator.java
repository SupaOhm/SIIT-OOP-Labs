import javax.swing.*; import java.awt.*; import java.awt.event.*;
public class BMICalculator extends JFrame implements ActionListener{
	JButton b = new JButton("Compute BMI");
	JLabel eyi = new JLabel("Enter your Information");
	JLabel cml = new JLabel("Your height (cm)");
	JLabel kgl = new JLabel("Your weight (kg)");
	JLabel result = new JLabel("BMI =");
	JTextField cmt = new JTextField(40);
	JTextField kgt = new JTextField(40);
	JPanel p1 = new JPanel();
	JPanel p2 = new JPanel();
	JPanel p3 = new JPanel();
	
	BMICalculator(String t){
		super(t);
		p1.setLayout(new GridLayout(1,1));
		p2.setLayout(new GridLayout(2,2));
		p3.setLayout(new GridLayout(2,1));
		p1.add(eyi);
		p2.add(cml);p2.add(cmt);
		p2.add(kgl);p2.add(kgt);
		p3.add(b);
		p3.add(result);
		b.addActionListener(this);
		cmt.addActionListener(this);
		kgt.addActionListener(this);
		setLayout(new GridLayout(3,1));
		add(p1);add(p2);add(p3);
		setSize(400,200);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==b) {
			double h = Double.parseDouble(cmt.getText());
			double w = Double.parseDouble(kgt.getText());
			result.setText("BMI = " + (Math.round(ComputeBMI(w,h)*100.0))/100.0);
		}
	}
	public double ComputeBMI(double w, double h) {
		double hm = h/100;
		return w/(hm*hm);
	}
	public static void main(String[] args) {
		BMICalculator bmi = new BMICalculator("My BMI Calculator");
	}
}
