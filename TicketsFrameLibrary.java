package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;


public class TicketsFrameLibrary extends JFrame{
    
    //panels
    private JPanel headingPn1;
    private JPanel namePn1;
    private JPanel surnamePn1;
    private JPanel cellphonePn1;
    private JPanel customerDetailsPn1;
    private JPanel homeTeamPn1;
    private JPanel awayTeamPn1;
    private JPanel ticketCostPn1;
    private JPanel numTicketsPn1;
    private JPanel totAmtDuePn1;
    private JPanel ticketsPn1;
    private JPanel btnsPn1;
    private JPanel ticketsBtnsCombinedPn1;
    private JPanel mainPn1;
    
    //labels
    private JLabel headingLb1;
    private JLabel nameLb1;
    private JLabel surnameLb1;
    private JLabel cellphoneLb1;
    private JLabel homeTeamLb1;
    private JLabel awayTeamLb1;
    private JLabel ticketCostLb1;
    private JLabel numTicketsLb1;
    private JLabel totAmtDueLb1;
    
    //textfields
    private JTextField nameTxtFld;
    private JTextField surnameTxtFld;
    private JTextField cellphoneTxtFld;
    private JTextField homeTeamTxtFld;
    private JTextField awayTeamTxtFld;
    private JTextField ticketCostTxtFld;
    private JTextField totAmtDueTxtFld;
    
    private JSlider numTicketsSld;
    
    //buttons
    private JButton buyBtn;
    private JButton clearBtn;
    private JButton exitBtn;
    
    //construct frame
    public TicketsFrameLibrary(){
        
        //set up the frame
        setTitle("Ticket sales");
        setSize(600, 650);
        setResizable(true);
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        //create panels
        headingPn1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        namePn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        surnamePn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cellphonePn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        customerDetailsPn1 = new JPanel(new GridLayout(3, 1, 1, 1));
        customerDetailsPn1.setBorder(new TitledBorder(new LineBorder(Color.BLUE, 2), "Customer details"));
        
        homeTeamPn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        awayTeamPn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ticketCostPn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        numTicketsPn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        totAmtDuePn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        ticketsPn1 = new JPanel(new GridLayout(5, 1, 1, 1));
        ticketsPn1.setBorder(new TitledBorder(new LineBorder(Color.BLUE, 2), "Tickets details"));
        
        btnsPn1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ticketsBtnsCombinedPn1 = new JPanel(new BorderLayout());
        mainPn1 = new JPanel(new BorderLayout());
        
        //labels
        headingLb1 = new JLabel("Soccer Match Tickets");
        headingLb1.setFont(new Font(Font.SERIF, Font.BOLD + Font.ITALIC, 40));
        headingLb1.setForeground(Color.CYAN);
        
        nameLb1 = new JLabel("Name:     ");
        surnameLb1 = new JLabel("Surname: ");
        cellphoneLb1 = new JLabel("Cellphone: ");
        homeTeamLb1 = new JLabel("Home team: ");
        awayTeamLb1 = new JLabel("Away Team: ");
        ticketCostLb1 = new JLabel("Cost price: R");
        numTicketsLb1 = new JLabel("Number of tickets required: ");
        totAmtDueLb1 = new JLabel("Total amount due: R");
        
        //textfields
        nameTxtFld = new JTextField(10);
        nameTxtFld.setFocusable(true);
        
        surnameTxtFld = new JTextField(10);
        cellphoneTxtFld = new JTextField(10);
        homeTeamTxtFld = new JTextField(10);
        awayTeamTxtFld = new JTextField(10);
        ticketCostTxtFld = new JTextField(10);
        
        totAmtDueTxtFld = new JTextField(20);
        totAmtDueTxtFld.setText("To be calculated later.");
        totAmtDueTxtFld.setEditable(false);
        
        numTicketsSld = new JSlider(1, 20);
        
        //create buttons
        buyBtn = new JButton("Buy");
        clearBtn = new JButton("Clear");
        exitBtn = new JButton("Exit");
        
        //add components to panels
        headingPn1.add(headingLb1);
        
        namePn1.add(nameLb1);
        namePn1.add(nameTxtFld);
        
        surnamePn1.add(surnameLb1);
        surnamePn1.add(surnameTxtFld);
        
        cellphonePn1.add(cellphoneLb1);
        cellphonePn1.add(cellphoneTxtFld);
        
        customerDetailsPn1.add(namePn1);
        customerDetailsPn1.add(surnamePn1);
        
        homeTeamPn1.add(homeTeamLb1);
        homeTeamPn1.add(homeTeamTxtFld);
        
        awayTeamPn1.add(awayTeamLb1);
        awayTeamPn1.add(awayTeamTxtFld);
        
        ticketCostPn1.add(ticketCostLb1);
        ticketCostPn1.add(ticketCostTxtFld);
        
        numTicketsPn1.add(numTicketsLb1);
        numTicketsPn1.add(numTicketsSld);
        
        totAmtDuePn1.add(totAmtDueLb1);
        totAmtDuePn1.add(totAmtDueTxtFld);
        
        ticketsPn1.add(homeTeamPn1);
        ticketsPn1.add(awayTeamPn1);
        ticketsPn1.add(ticketCostPn1);
        ticketsPn1.add(numTicketsPn1);
        ticketsPn1.add(totAmtDuePn1);
        
        btnsPn1.add(buyBtn);
        btnsPn1.add(clearBtn);
        btnsPn1.add(exitBtn);
        
        ticketsBtnsCombinedPn1.add(ticketsPn1, BorderLayout.CENTER);
        ticketsBtnsCombinedPn1.add(btnsPn1, BorderLayout.SOUTH);
        
        mainPn1.add(headingPn1, BorderLayout.NORTH);
        mainPn1.add(customerDetailsPn1, BorderLayout.CENTER);
        mainPn1.add(ticketsBtnsCombinedPn1, BorderLayout.SOUTH);
        
        //add main frame to the panel of the current frame
        add(mainPn1);
        
        //pack
        pack();
        
        //make frame visible
        setVisible(true);          
    }
  
}
