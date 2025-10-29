import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ControlPanel extends JPanel{
	public ControlPanel(){
		setLayout(new GridLayout(1,3));
		AdjustPanel ch = new AdjustPanel("Ch");
		AdjustPanel vol = new AdjustPanel("Vol");
		JPanel panel = new JPanel();
		panel.setLayout(new FlowLayout());
		JButton onoff = new JButton("On/Off");
		panel.add(onoff);
		add(ch);
		add(vol);
		add(panel);
	}
}