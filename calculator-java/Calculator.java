import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsConfiguration;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Calculator implements ActionListener {
	
	boolean isOperatorClicked=false;
	String oldValue;
	
	
	
	JButton SevenButton;
	JButton EightButton;
	JButton NineButton;
	JButton FourButton; 
	JButton FiveButton;
	JButton SixButton;
	JButton OneButton;
	JButton TwoButton;
	JButton ThreeButton;
	JButton DotButton;
	JButton ZeroButton;
	JButton EquelButton;
	JButton DivButton;
	JButton MultiButton;
	JButton SubstraButton;
	JButton PlusButton;
	JButton ClearButton;
	JFrame jf;
	JLabel displayLabel;
	String operator = "";
	double result;
	double oldValueF;
	double newValueF;
	

	
	
public Calculator() {
	GraphicsConfiguration Calculator;
    jf=new JFrame("Calculator");
	jf.setSize(500,500);
	jf.setLayout(null);
	jf.setLocation(1000,120);
	
	displayLabel=new JLabel("");
	displayLabel.setFont(new Font("Arial", Font.BOLD, 35));
	displayLabel.setBounds(30, 40, 430, 50);
	displayLabel.setBackground(Color.DARK_GRAY);
	displayLabel.setForeground(Color.white);
	displayLabel.setOpaque(true);
	displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
	
	jf.add(displayLabel);
	
 SevenButton=new JButton("7");
	SevenButton.setBounds(30, 110, 50, 50);
	SevenButton.setFont(new Font("Arial", Font.BOLD, 25));
	SevenButton.addActionListener(this);
	jf.add(SevenButton);
	
EightButton=new JButton("8");
	EightButton.setBounds(100, 110, 50, 50);
	EightButton.setFont(new Font("Arial", Font.BOLD, 25));
	EightButton.addActionListener(this);
	jf.add(EightButton);
	
NineButton=new JButton("9");
	NineButton.setBounds(170, 110, 50, 50);
	NineButton.setFont(new Font("Arial", Font.BOLD, 25));
	NineButton.addActionListener(this);
    jf.add(NineButton);
			
	
	
FourButton=new JButton("4");
	FourButton.setBounds(30, 180, 50, 50);
	FourButton.setFont(new Font("Arial", Font.BOLD, 25));
	FourButton.addActionListener(this);
	jf.add(FourButton);
	
FiveButton=new JButton("5");
	FiveButton.setBounds(100, 180, 50, 50);
	FiveButton.setFont(new Font("Arial", Font.BOLD, 25));
	FiveButton.addActionListener(this);
	jf.add(FiveButton);
	
SixButton=new JButton("6");
	SixButton.setBounds(170, 180, 50, 50);
	SixButton.setFont(new Font("Arial", Font.BOLD, 25));
	SixButton.addActionListener(this);
	jf.add(SixButton);
	
	
	
OneButton=new JButton("1");
	OneButton.setBounds(30, 250, 50, 50);
	OneButton.setFont(new Font("Arial", Font.BOLD, 25));
	OneButton.addActionListener(this);
	jf.add(OneButton);
	
TwoButton=new JButton("2");
	TwoButton.setBounds(100, 250, 50, 50);
	TwoButton.setFont(new Font("Arial", Font.BOLD, 25));
	TwoButton.addActionListener(this);
	jf.add(TwoButton);
	
ThreeButton=new JButton("3");
	ThreeButton.setBounds(170, 250, 50, 50);
	ThreeButton.setFont(new Font("Arial", Font.BOLD, 25));
	ThreeButton.addActionListener(this);
	jf.add(ThreeButton);
	
	
DotButton=new JButton(".");
	DotButton.setBounds(30, 320, 50, 50);
	DotButton.setFont(new Font("Arial", Font.BOLD, 25));
	DotButton.addActionListener(this);
	jf.add(DotButton);
	
ZeroButton=new JButton("0");
	ZeroButton.setBounds(100, 320, 50, 50);
	ZeroButton.setFont(new Font("Arial", Font.BOLD, 25));
	ZeroButton.addActionListener(this);
	jf.add(ZeroButton);
	
EquelButton=new JButton("=");
	EquelButton.setBounds(170, 320, 50, 50);
	EquelButton.setFont(new Font("Arial", Font.BOLD, 25));
	EquelButton.addActionListener(this);
	jf.add(EquelButton);
	
	
	
DivButton=new JButton("/");
	DivButton.setBounds(240, 110, 50, 50);
	DivButton.setFont(new Font("Arial", Font.BOLD, 25));
	DivButton.addActionListener(this);
	jf.add(DivButton);
	
MultiButton=new JButton("x");
	MultiButton.setBounds(240, 180, 50, 50);
	MultiButton.setFont(new Font("Arial", Font.BOLD, 25));
	MultiButton.addActionListener(this);
	jf.add(MultiButton);
	
SubstraButton=new JButton("-");
	SubstraButton.setBounds(240, 250, 50, 50);
	SubstraButton.setFont(new Font("Arial", Font.BOLD, 25));
	SubstraButton.addActionListener(this);
	jf.add(SubstraButton);
	
PlusButton=new JButton("+");
	PlusButton.setBounds(240, 320, 50, 50);
	PlusButton.setFont(new Font("Arial", Font.BOLD, 25));
	PlusButton.addActionListener(this);
	jf.add(PlusButton);
	
	ClearButton=new JButton("Clear");
	ClearButton.setBounds(340, 320, 100, 50);
	ClearButton.setFont(new Font("Arial", Font.BOLD, 25));
	ClearButton.addActionListener(this);
	jf.add(ClearButton);
	
	
	
	jf.setVisible(true);
	
	jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
}
public static void main(String[] args) {
	new Calculator();
}

public void actionPerformed(ActionEvent e) {
	
	if(e.getSource()==SevenButton) {
		if(isOperatorClicked) {
			displayLabel.setText("7");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(displayLabel.getText()+"7");
	}
	}
	else if(e.getSource()==EightButton){
		if(isOperatorClicked) {
			displayLabel.setText("8");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(displayLabel.getText()+"8");
	}
	}
	else if(e.getSource()==NineButton){
		if(isOperatorClicked) {
			displayLabel.setText("9");
			isOperatorClicked=false;
		}else {
		displayLabel.setText(displayLabel.getText()+"9");
	}
	}
    else if(e.getSource()==FourButton){
    	if(isOperatorClicked) {
			displayLabel.setText("4");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"4");
	}
    }
    else if(e.getSource()==FiveButton){
    	if(isOperatorClicked) {
			displayLabel.setText("5");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"5");
    }
    }
    else if(e.getSource()==SixButton){
    	if(isOperatorClicked) {
			displayLabel.setText("6");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"6");
    }
    }
    else if(e.getSource()==OneButton){
    	if(isOperatorClicked) {
			displayLabel.setText("1");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"1");
    }
    }
    else if(e.getSource()==TwoButton){
    	if(isOperatorClicked) {
			displayLabel.setText("2");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"2");
    }
    }
    else if(e.getSource()==ThreeButton){
    	if(isOperatorClicked) {
			displayLabel.setText("3");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"3");
    }
    }
	
	
	
	
	
    else if(e.getSource()==DotButton){
    	if(isOperatorClicked) {
            displayLabel.setText("0.");
            isOperatorClicked = false;
    	}
    	else if (!displayLabel.getText().contains(".")) {
    		 displayLabel.setText(displayLabel.getText()+".");
    	}
    }
    else if(e.getSource()==ZeroButton){
    	if(isOperatorClicked) {
			displayLabel.setText("0");
			isOperatorClicked=false;
		}else {
    	displayLabel.setText(displayLabel.getText()+"0");
    }
    }
    else if(e.getSource()==EquelButton){
    	String newValue=displayLabel.getText();
    	if(oldValue.isEmpty() || newValue.isEmpty()) { 
            return;
    	}
    	 oldValueF=Double.parseDouble(oldValue);
    	 newValueF=Double.parseDouble(newValue);
    	 calculate();
    	displayLabel.setText(result+"");
    }
    else if(e.getSource()==DivButton){
    	
    	handleOperator("/");
    	displayLabel.setText("/");
    }
    else if(e.getSource()==MultiButton){
    	
    	handleOperator("x");
    	displayLabel.setText("x");
    }
    else if(e.getSource()==SubstraButton){
    	
    	handleOperator("-");
    	displayLabel.setText("-");
    }
    else if(e.getSource()==PlusButton){
    	
    	handleOperator("+");
    	displayLabel.setText("+");
    }
    else if(e.getSource()==ClearButton){
    	displayLabel.setText(" ");
    	operator = "";
        oldValue = "";
        oldValueF = 0;
        newValueF = 0;
        isOperatorClicked = false;
    }
}
public void calculate() {
	switch(operator) {
	case "+":
        result = oldValueF+newValueF;
        break;
    case "-":
        result = oldValueF-newValueF;
        break;
    case "x":
        result = oldValueF*newValueF;
        break;
    case "/":
        if (newValueF == 0) {
            displayLabel.setText("Error");
            return;
        }
        result = oldValueF/newValueF;
        break;
}
	
		
	}
public void handleOperator(String newOperator) {
	if (!operator.isEmpty() && !oldValue.isEmpty()) {
        try {
            oldValueF = Double.parseDouble(oldValue);
            newValueF = Double.parseDouble(displayLabel.getText());
            calculate();
            
            oldValue = result + ""; 
            oldValueF = result;
            displayLabel.setText(result + "");
            
        } 
        catch (Exception e) {
        }
    } 
	else {
		oldValue = displayLabel.getText();
    }
    
    operator = newOperator;
    isOperatorClicked = true;

        }
}
