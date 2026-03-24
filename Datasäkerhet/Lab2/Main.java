/*
Through the BB message you should have received a group personalized file named lab2.zip for this task, check your inbox. 
This file is group specific and you have to use it for solving this assignment. 
In this ZIP file there is a pre-compiled Secret.class file and the Main.java file that 
shows the sample usage of the interface of the the Secret class. The Secret class has only two public methods:
  void verifyPassword(String pw);
  String getSecret();
After creating an instance of the Secret class you first verify a password (to simplify the exercise it only contains digits) 
and then you can recover the secret embedded in the class with getSecret(). 
Method getSecret() only returns the secret after successful verification of the password, otherwise it gives null. 
To compile and run the code on the command line you simply say 
	(note: you need minimum Java 11 for this, or in any case, 
	if there are problems compiling this then it is probably related to the Java compiler version):
 javac Main.java
 java Main
Method verifyPassword(...) has a timing leak similar to the one discussed in Lecture 8, 
moreover, the code has a deliberate delay of 10ms on each character check to make measuring execution time easier. 
Your task is to recover the password that the class expects and then use it to reveal the secret which is the final answer to this exercise. 
The intended method of attacking the Secret class is to do timing analysis through a crafted Java code that measures execution time, 
however, any method that will lead you to the discovery of the password and secret is acceptable 
(apart from, obviously, using someone else’s solution). Finally, regardless of the method, you should briefly describe how you did it.
Hint 1: Using System.currentTimeMillis() to measure execution time should be sufficient, even though it only measures time down to 1ms.
Hint 2: Any timing experiments in Java may have to be repeated several times to get the right result. This is because the JVM may introduce its own execution delays caused by context switching or similar phenomena in the OS (like caching).
Bonus question (optional): can you also discover how is the secret that you reveal related to the recovered password?
 */

public class Main {

	public static void main(String[] args) {
		Secret s = new Secret();
		String solution = "";
		String str;
		String buffer = "aaaaaaaaaaaaaaa";
		long t1, t2; 
		long[] sum = new long[10];
		long max = 0;
		int temp = 0;
		for (int i = 0; i < 16; i++) {
			System.out.println("Testing digit " + (i + 1));
			max = 0;
			for (int j = 0; j < 10; j++) {
				sum[j] = 0;
				for (int k = 0; k < 25; k++) {
					str = solution + j + buffer.substring(i);
					t1 = System.currentTimeMillis();
					s.verifyPassword(str);
					t2 = System.currentTimeMillis();
					sum[j] += (t2 - t1);
				}
			}
			for (int l = 0; l < sum.length; l++) {
				if (sum[l] > max) {
					max = sum[l];
					temp = l;
				}
			}
			solution = solution + temp;
			System.out.println("Current solution: " + solution);
		}
		s.verifyPassword(solution);
		System.out.println(s.getSecret());
	}

}
