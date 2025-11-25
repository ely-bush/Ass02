import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
public class RandProductSearch extends JFrame{
    JTextArea searchedTextArea = new JTextArea();
    JTextField searchTextField = new JTextField(40);
    JButton loadButton = new JButton("choose a file");
    JButton searchButton = new JButton("Search");
    File file;
    public RandProductSearch(){
        super.setTitle("Rand Product Search");
        setLayout(new BorderLayout());
        setSize(800,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchTextField);
        topPanel.add(searchButton);
        add(topPanel, BorderLayout.NORTH);
        JPanel centerPanel = new JPanel();
        JScrollPane originalScrollPane = new JScrollPane(searchedTextArea);
        originalScrollPane.setPreferredSize(new Dimension(800, 1000));
        centerPanel.add(originalScrollPane);
        add(centerPanel, BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Load File:"));
        bottomPanel.add(loadButton);
        add(bottomPanel, BorderLayout.SOUTH);

        loadButton.addActionListener(e ->loadFile());
        searchButton.addActionListener(e -> search());
        setVisible(true);
    }
    public void loadFile(){
        JFileChooser chooser = new JFileChooser(System.getProperty("user.dir"));
        if(chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) file = chooser.getSelectedFile();
        loadButton.setText(file.getName());
    }
    public String readString(RandomAccessFile raf, int length) throws IOException{
        StringBuilder string = new StringBuilder();
        for(int i = 0; i < length; i++) string.append(raf.readChar());
        return string.toString();
    }
    public void search(){
        String search = searchTextField.getText();
        if(file == null){
            JOptionPane.showMessageDialog(this,"Select a file");
            return;
        }
        if(search.isEmpty()){
            JOptionPane.showMessageDialog(this,"Enter search text");
            return;
        }
        try(RandomAccessFile raf = new RandomAccessFile(file, "r")){
            searchedTextArea.setText("");
            int size = (35 + 75 + 6 + 4) * 2;
            for(int i = 0; i < raf.length() / size; i++){
                String name = readString(raf, 35).trim();
                String description = readString(raf, 75).trim();
                String id = readString(raf, 6).trim();
                double price = raf.readDouble();
                String product = name + ", "  + description + ", " + id + ", " + price;
                if(product.contains(search)) searchedTextArea.setText(product);
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new RandProductSearch();
    }
}
