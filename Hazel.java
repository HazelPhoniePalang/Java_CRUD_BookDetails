package special_exam;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Hazel {
	static DefaultTableModel model;
	static JTable table;
	

	public static void main(String[] args) {
		JFrame frame = new JFrame();
		
		String [] book = {"Book Title", "Category", "Author", "Book ID"};
		model = new DefaultTableModel(book,0);
		
		JLabel title = new JLabel("Book Title: ");
		title.setBounds(20, 10, 100, 30);
		frame.add(title);
		
		JTextField BT = new JTextField();
		BT.setBounds(90, 15, 100, 20);
		frame.add(BT);
		
		JLabel category = new JLabel("Category: ");
		category.setBounds(20, 50, 100, 30);
		frame.add(category);
		
		JTextField Cat = new JTextField();
		Cat.setBounds(90, 55, 100, 20);
		frame.add(Cat);
		
		JLabel author = new JLabel("Author: ");
		author.setBounds(300, 10, 100, 30);
		frame.add(author);
		
		JTextField au = new JTextField();
		au.setBounds(370, 15, 100, 20);
		frame.add(au);
		
		JLabel id = new JLabel("Book ID: ");
		id.setBounds(300, 50, 100, 30);
		frame.add(id);
		
		JTextField BId = new JTextField();
		BId.setBounds(370, 55, 100, 20);
		frame.add(BId);
		
		JButton add = new JButton();
		add.setText("Add");
		add.setBounds(100, 410, 60, 20);
		add.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				String bookTitle = BT.getText();
				String category = Cat.getText();
				String author = au.getText();
				String bookId = BId.getText();
				model.addRow(new Object[] {bookTitle, category, author, bookId});
				
				SaveToFile();
				
			}
				
				public void SaveToFile() {
					try (BufferedWriter writer = new BufferedWriter(new FileWriter("bookstore.txt", true))) {
						writer.write(BT+ ","+ Cat +","+au + "," + BId);
						writer.newLine();
						JOptionPane.showMessageDialog(null, "Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
					} catch (IOException e) {
						JOptionPane.showMessageDialog(null, "Error. Please Try Again", "Error", JOptionPane.ERROR_MESSAGE);
					}

			}});
		frame.add(add);
		
		JButton edit = new JButton();
		edit.setText("Edit");
		edit.setBounds(230, 410, 60, 20);
		edit.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
				if(selectedRow != -1) {
					model.setValueAt(BT.getText(), selectedRow, 0);
					model.setValueAt(Cat.getText(), selectedRow, 1);
					model.setValueAt(au.getText(), selectedRow, 2);
					model.setValueAt(BId.getText(), selectedRow, 3);
					
					updateFile();
				}
					
			}

			private void updateFile() {
				try(BufferedWriter writer = new BufferedWriter(new FileWriter("bookstore.txt", true))){
					writer.write(BT+","+Cat+ ","+au+","+BId);
					writer.newLine();
					JOptionPane.showMessageDialog(null, "Edited Successfully", "Succes", JOptionPane.INFORMATION_MESSAGE);
				} catch (IOException e) {
					JOptionPane.showMessageDialog(null, "Error. Please Try Again", "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
		});
		
		frame.add(edit);
		
		JButton delete = new JButton();
		delete.setText("Delete");
		delete.setBounds(360, 410, 80, 20);
		
		delete.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedRow = table.getSelectedRow();
				if(selectedRow != -1) {
					model.removeRow(selectedRow);
					JOptionPane.showMessageDialog(null, "Deleted", "delete", JOptionPane.OK_OPTION);
				}
				
			}
			
			
		});
		
		frame.add(delete);
		
		JButton clear = new JButton();
		clear.setText("Clear");
		clear.setBounds(500, 410, 90, 20);
		clear.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				BT.setText("");
				Cat.setText("");
				au.setText("");
				BId.setText("");
				
				JOptionPane.showMessageDialog(null, "Cleared", "Clear", JOptionPane.PLAIN_MESSAGE);
			}
			
		});
		frame.add(clear);
		
		table = new JTable(model);
		JScrollPane scroll = new JScrollPane(table);
		scroll.setBounds(50, 100, 600, 300);
		frame.add(scroll);
		
		frame.setBounds(0, 0, 700, 500);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		

	}

}
