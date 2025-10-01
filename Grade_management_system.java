import java.util.*;
public class Grading {
	public static void main(String[] args) {
		
		        //Scanner class
				Scanner in=new Scanner(System.in);
				
				//Instruction
				System.out.println("\t\t\t\t     Welcome to the Student Grading System\n\n* Please follow the instruction below to get started: ");
				System.out.println("1)Enter the details of each student, depending on the input asked \n2)Maximum marks for each subject is alloted 100 \n3)The program will calculate the overall grade and display the results\n4)Number of character for subject name should not exceed 37");
				

				System.out.print("\n\nHow many student grades do you want to calculate :");
				int n=in.nextInt();
				
				//supporting var where total to store the total marks
				int i,y,j,z,k,l,total=0;
				
				//store tab space 
				String tab[][]=new String[10][10];
				
				//store no. of subjects
				int nos[]=new int[20];
				
				//store length of each subject 
				int len[][]=new int[20][20];
				String f="pass",ta="";
				
				//store students roll no
				int r[]=new int[n];
				
				//store subname
				String subname[][]=new String[20][20];
				
				//store students name
				String s[]=new String[n];
				
				//percentage of each students
				float per;
				
				//stores total marks obtained by each students
				int tot[]=new int[n];
				
				//score in various subject by each students
				int score[][]=new int[20][20];
				
				for(i=0;i<n;i++){
					//differientiating each details of students
					System.out.println("\nEnter the details of Student "+(i+1)+" :");
					System.out.print("Enter Name :");
					//consume the newline character that is created at the time of taking input for no. of students
					in.nextLine();
					s[i]=in.nextLine();
					System.out.print("Enter Roll no :");
					r[i]=in.nextInt();
					System.out.print("How many subjects :");
					nos[i]=in.nextInt();
					for(j=0;j<nos[i];j++){
						for(k=j;k<=j;k++)
						{
							System.out.print("Enter Name of Subject "+(k+1)+" :");
							in.nextLine();
							subname[i][j]=in.nextLine();
						}
						for(y=j;y<=j;y++)
						{
							len[i][j]=subname[i][j].length();
						}
						
						if(len[i][j]<5 && len[i][j]>=0)
							tab[i][j]="\t\t\t\t\t";
						else if(len[i][j]<13 && len[i][j]>4) 
							tab[i][j]="\t\t\t\t";
						else if(len[i][j]>12 && len[i][j]<21)
							tab[i][j]="\t\t\t";
						else if(len[i][j]>20 && len[i][j]<29)
							tab[i][j]="\t\t";
						else if(len[i][j]>28 && len[i][j]<37)
							tab[i][j]="\t";
						else
							tab[i][j]="";
						
						for(l=j;l<=j;l++) {
						  System.out.print("Enter the score in "+subname[i][j]+" out of 100 :");
						  //storing score in each subjects
						  score[i][j]=in.nextInt();
						
						  if(score[i][j]>100 )
						  {
							  System.out.println("WARNING MESSAGE :ENTER MARKS < 101");
							  l--;
						  }
						  else if(score[i][j]<0)
						  {
							  System.out.println("WARNING MESSAGE :ENTER MARKS > -1");
							  l--;
						  }
					}
					//calculating maximum marks
					tot[i]=nos[i]*100;
				    }
				}
				
				for(i=0;i<n;i++)
				{
					f="pass";
					//displaying the details of each students
					System.out.println("\n\nResult of Student "+(i+1)+" :" );
					System.out.println("Name :"+s[i]);
					System.out.println("Roll no :"+r[i]);
					System.out.println("Performance in Subject :");
					total=0;
					System.out.println("-----------------------------------------------------------------");
					System.out.println("   SUBJECT NAME \t\t\t|   MARKS   \t\t|");
					System.out.println("-----------------------------------------------------------------");
					for(j=0;j<nos[i];j++){
						System.out.print("   "+subname[i][j]);
						if(score[i][j]<100)
							ta="\t\t\t";
						else
							ta="\t\t";
						System.out.println(tab[i][j]+"|    "+score[i][j]+""+ta+"|");
						System.out.println("-----------------------------------------------------------------");
					}
					for(j=0;j<nos[i];j++){
						if(score[i][j]<33){
							f="fail";
							System.out.println("Grade :F\t\t\t\t\t\t\t|");
							System.out.println("-----------------------------------------------------------------");
							break;
						}
					    else
						{
								total=total+score[i][j];
						}
					}
					if(f!="fail"){
						per=(float)total/tot[i]*100;
						if(Double.isNaN(per)) {
							f="fail";
							continue;
						}
						System.out.printf("Percentage :%.2f\t\t\t\t\t\t|\n",per);
						if(per>=80)
							System.out.println("Grade :A\t\t\t\t\t\t\t|");
						else if(per>=70 && per<80)
							System.out.println("Grade :B\t\t\t\t\t\t\t|");
						else if(per>=60 && per<70)
							System.out.println("Grade :C\t\t\t\t\t\t\t|");
						else
							System.out.println("Grade :D\t\t\t\t\t\t\t|");
						System.out.println("-----------------------------------------------------------------");
						}
					
					
				}
				System.out.println("\n\n\t\t\t\tTHANK YOU FOR USING OUR STUDENT GRADING SYSTEM ");
	}
}
