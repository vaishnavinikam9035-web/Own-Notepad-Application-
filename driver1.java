import java.io.*;
import java.awt.*;
import java.awt.event.*;
class A extends Frame
{
	A()
	{
		MenuBar mb=new MenuBar();
		setMenuBar(mb);
		Menu file=new Menu("File");		
		MenuItem m1=new MenuItem("New",new MenuShortcut(KeyEvent.VK_N));
		MenuItem m2=new MenuItem("New Window                     Ctrl+Shift+N");
		MenuItem m3=new MenuItem("Open",new MenuShortcut(KeyEvent.VK_O));
		MenuItem m4=new MenuItem("Save",new MenuShortcut(KeyEvent.VK_S));
		MenuItem m5=new MenuItem("Save As                   Ctrl+Shift+S");
		MenuItem m6=new MenuItem("Page setup");
		MenuItem m7=new MenuItem("Print",new MenuShortcut(KeyEvent.VK_P));
		MenuItem m8=new MenuItem("Exit");

		mb.add(file);
		file.add(m1);
		file.add(m2);
		file.add(m3);
		file.add(m4);
		file.add(m5);
		file.addSeparator();
		file.add(m6);
		file.add(m7);
		file.addSeparator();
		file.add(m8);
		
		Menu Edit=new Menu("Edit");		
		MenuItem n1=new MenuItem("Undo",new MenuShortcut(KeyEvent.VK_Z));
		MenuItem n2=new MenuItem("Cut",new MenuShortcut(KeyEvent.VK_X));
		MenuItem n3=new MenuItem("Copy",new MenuShortcut(KeyEvent.VK_C));
		MenuItem n4=new MenuItem("Paste",new MenuShortcut(KeyEvent.VK_V));
		MenuItem n5=new MenuItem("Delete                          Del");
		MenuItem n6=new MenuItem("Search with Bing",new MenuShortcut(KeyEvent.VK_E));
		MenuItem n7=new MenuItem("Find",new MenuShortcut(KeyEvent.VK_F));
		MenuItem n8=new MenuItem("Find Next",new MenuShortcut(KeyEvent.VK_F3));
		MenuItem n9=new MenuItem("Find Prvious                           Ctrl+Shift+F3");
		MenuItem n10=new MenuItem("replace",new MenuShortcut(KeyEvent.VK_H));
		MenuItem n11=new MenuItem("Go To",new MenuShortcut(KeyEvent.VK_G));
		MenuItem n12=new MenuItem("Select All",new MenuShortcut(KeyEvent.VK_A));
		MenuItem n13=new MenuItem("Time/Date",new MenuShortcut(KeyEvent.VK_F5));


		mb.add(Edit);
		Edit.add(n1);
		Edit.addSeparator();
		Edit.add(n2);
		Edit.add(n3);
		Edit.add(n4);
		Edit.add(n5);
		Edit.addSeparator();
		Edit.add(n6);
		Edit.add(n7);
		Edit.add(n8);
		Edit.add(n9);
		Edit.add(n10);
		Edit.add(n11);
		Edit.addSeparator();
		Edit.add(n12);
		Edit.add(n13);

		Menu format=new Menu("Format");		
		MenuItem o1=new MenuItem("Word Wrap");
		MenuItem o2=new MenuItem("Font...");

		mb.add(format);
		format.add(o1);
		format.add(o2);

		Menu view=new Menu("View");		
		MenuItem p1=new MenuItem("Zoom");
		MenuItem p2=new MenuItem("Status Bar");
	
		mb.add(view);
		view.add(p1);
		view.add(p2);


		Menu help=new Menu("Help");		
		MenuItem q1=new MenuItem("View Help");
		MenuItem q2=new MenuItem("Send Feedback");
		MenuItem q3=new MenuItem("About Notepad");

		mb.add(help);
		help.add(q1);
		help.add(q2);
		help.addSeparator();
		help.add(q3);

		TextArea t=new TextArea();
		add(t);

		m1.addActionListener(new ActionListener()  	
		{
   			 public void actionPerformed(ActionEvent e)
    			{
                		t.setText("");
       			        File currentFile = null;

    			}
		});

		
		m3.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				FileDialog fd=new FileDialog(A.this,"Open File",FileDialog.LOAD);
				fd.setVisible(true);
				
				if(fd.getFile()!=null)
				{
					try
					{
						File f=new File(fd.getDirectory() + fd.getFile());
						BufferedReader br=new BufferedReader(new FileReader(f));
						t.setText(" ");
						String line;
						while((line=br.readLine()) !=null)
						{
							t.append(line+"\n");
						}
						br.close();
					}
					catch(Exception ex)
					{
						System.out.println(ex);
					}
				}
			}
		});

		m4.addActionListener(new ActionListener()  
		{
   			 public void actionPerformed(ActionEvent e)
    			{
        			FileDialog fd = new FileDialog(A.this, "Save As", FileDialog.SAVE);
        			fd.setVisible(true);

       				 if (fd.getFile() != null)
        			{
            				try
            				{
                
                				File f = new File(fd.getDirectory(), fd.getFile());

               					 BufferedWriter bw = new BufferedWriter(new FileWriter(f));
               					 bw.write(t.getText());
               					 bw.close();
            				}
            				catch (IOException ex)
            			 	{
                				System.out.println("Error saving file: " + ex);
            				}
       			       }
    			}
		});


		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent e)
			{
				dispose();
			}
		});
	}
}
class driver
{
	public static void main(String arg[])
	{
		A a=new A();
		a.setVisible(true);
		a.setSize(700,700);
		a.setTitle("Notepad");
	}
}