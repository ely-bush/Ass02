import java.util.ArrayList;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.swing.*;
import java.awt.*;
public class RandProductMaker extends JFrame {
    ArrayList<Product> productList = new ArrayList<>();
    JTextArea recordCountTextArea = new JTextArea();
    JButton saveButton = new JButton("Save");
    JButton addButton = new JButton("Add record");
    JTextField priceTextField = new JTextField(6);
    JTextField nameTextField = new JTextField(35);
    JTextField descriptionTextField = new JTextField(75);
    JTextField idTextField = new JTextField(6);
    int recordNumber = 0;
    public RandProductMaker(){
        super("Rand Product Maker");
        setSize(800, 800);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE   );

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Name:"));
        topPanel.add(nameTextField);
        topPanel.add(new JLabel("Description:"));
        topPanel.add(descriptionTextField);
        topPanel.add(new JLabel("ID:"));
        topPanel.add(idTextField);
        topPanel.add(new JLabel("Price:"));
        topPanel.add(priceTextField);
        add(topPanel,BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(addButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(new JLabel("Number of records:"));
        bottomPanel.add(recordCountTextArea);
        add(bottomPanel,BorderLayout.SOUTH);

        setVisible(true);
        addButton.addActionListener(e -> addRecord());
        saveButton.addActionListener(e -> saveRecords());
    }
    public void addRecord(){
        if(nameTextField.getText().isEmpty() || descriptionTextField.getText().isEmpty() || idTextField.getText().isEmpty() || priceTextField.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please fill out every field");
            return;
        } else{
            try{
                Double.parseDouble(priceTextField.getText());
            } catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Price needs to be a number");
                return;
            }
        }
        if(nameTextField.getText().length() > 35){
            JOptionPane.showMessageDialog(null, "Name must be less than 35 characters");
            return;
        }
        if(idTextField.getText().length() > 6){
            JOptionPane.showMessageDialog(null, "ID must be less than 6 characters");
            return;
        }
        if(descriptionTextField.getText().length() > 75){
            JOptionPane.showMessageDialog(null, "Description must be less than 75 characters");
            return;
        }
        productList.add(new Product(nameTextField.getText(), descriptionTextField.getText(), idTextField.getText(), Double.parseDouble(priceTextField.getText())));
        recordNumber++;
        recordCountTextArea.setText(String.valueOf(recordNumber));
        nameTextField.setText("");
        idTextField.setText("");
        priceTextField.setText("");
        descriptionTextField.setText("");
    }
    public void saveRecords(){
        try(RandomAccessFile raf = new RandomAccessFile("RandProducts.txt", "rw")) {
            for(Product product:productList){
                raf.writeChars(pad(product.getName(), 35));
                raf.writeChars(pad(product.getDescription(), 75));
                raf.writeChars(pad(product.getID(), 6));
                raf.writeDouble(product.getCost());
            }
        } catch(IOException e){
            e.printStackTrace();
        }
    }
    public static String pad(String str, int length){
        StringBuilder stringBuilder = new StringBuilder(str.trim());
        while(stringBuilder.length() < length) stringBuilder.append(" ");
        if(stringBuilder.length() > length) return stringBuilder.substring(0, length);
        return stringBuilder.toString();
    }
    public static void main(String[] args){
        new RandProductMaker();
    }
}
