package talloyota;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class AllCodeForJava {


	
	// 1.REMOVE DUPLICATE FROM LIST

		// 2.TAKE DATA FROM HASHTABLE

		// 4.particular value exist from Hashtable

		// 5.Map to list convert

		// 7.Sort of arrayList

		// 8.DUPLICATE FROM TWO ARRAY

		// 9.REVERSE ARRAYLIST

		// 10.PRIME NUMBER

		// 11.FACTORIAL & FEBONACCI

		// 12.PYRAMID PATERN

		// 13.Ascending pyramid

		// 14.descending pyramid

		// 15.SORT AN ARRAY

		// 16.MAX AND SMAX FROM AN ARRAY

		// 17.MAX/MIN NUMBER FROM ARRAY

		// 18.PALINDROME

		// 19.LEADING AND TARILING SPACE

		// 20. EXCHANGE VALUE OF TWO STRING

		// 21.REV A STRING BY WORD

		// 22.REMOVE SPACE IN STRING

		// 23.REVERSE STRING

		// 24.REVERSE INT

		// 25.SUM OF INT
	// 25.SUM OF INT  

		// 26.PRESENCE OF VOWEL IN STRING

		// 27.ODD NUMBER & EVEN NUMBER FROM AN ARRAY

		// 28.swipe two number without using 3rd number

		// 29.ADD 2 ARRAY BY 3RD ARRAY

		// 30.REVERSE STRING WORDWISE

	
// *******************get number- of every word;
public static void main(String[] args) {
			String sen = "element is very very slow";
			String[] words = sen.toLowerCase().split("[^a-zA-Z]+");
			Map<String, Integer> chardata = new HashMap<String, Integer>();
			for (String word : words) {
				if (!word.isEmpty()) {
					chardata.put(word, chardata.getOrDefault(word, 0) + 1);
				}
			}
			for (Map.Entry<String, Integer> entry : chardata.entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}
		}

	
		// char and indexing of every char from a string
		public void getCharWithIndex() {
			String name = "verify the text";
			name = name.replace(" ", "");
			Map<Character, Integer> chardata = new HashMap<Character,Integer>();
			for (char c : name.toCharArray()) {
				chardata.put(c, chardata.getOrDefault(c, 0) + 1);
			}
			for (Map.Entry<Character, Integer> entry : chardata.entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}
		}
	

	// ***********************************coding for call a word and get index of
	// that
	// public static int getWordindex(String sen, String word) {
	// String[] words=sen.split(" ");
	//
	//
	// for(int i=0;i<words.length;i++) {
	// if(words[i].equalsIgnoreCase(word)) {
	// return i;
	// }
	// }return -1;
	// }
	//
	// public static void main(String[] args) {
	// String sen="i am a very good automation engineer";
	// String wordToFind="good";
	//
	// int index= getWordindex(sen,wordToFind);
	// if(index !=-1) {
	// System.out.println("word index:"+ index);
	// }else {
	// System.out.println("word not found");
	// }
	// }
	// ***************************ANAGRAM(rearrange word make new word)
	// public static boolean areAnagram(String st1,String st2) {
	// if(st1.length()!=st2.length()) {
	// return false;
	// }
	// char[] cc=st1.toCharArray();
	// char[]c=st2.toCharArray();
	//
	// Arrays.sort(cc);
	// Arrays.sort(c);
	//
	// return Arrays.equals(cc, c);
	// }
	//
	// public static void main(String[] args) {
	//
	// String one="rat";
	// String two="tar";
	// if(areAnagram(one,two)) {
	// System.out.println("anagram");
	// }else {
	// System.out.println("not anagram");
	// }
	// }
	// Create a function that takes the 2 adjacent values and prints out each pair
	// of values if the sum is equal to 5
	// Example: list contains 1, 2, 3, 0, 4, 1, 5, 0
	// Output should be
	// 2 3
	// 4 1
	// 5 0

//	public static void main(String[] args) {
//		// Example list
//		List<Integer> numbers = new ArrayList<>();
//		numbers.add(1);
//		numbers.add(2);
//		numbers.add(3);
//		numbers.add(0);
//		numbers.add(4);
//		numbers.add(1);
//		numbers.add(5);
//		numbers.add(0);
//
//		// Call the function to print pairs with sum 5
//		printPairsWithSumFive(numbers);
//	}

	// Function to print each pair whose sum equals 5
	public static void printPairsWithSumFive(List<Integer> list) {
		// Loop through the list, checking each adjacent pair
		for (int i = 0; i < list.size() - 1; i++) {
			// Check if the sum of adjacent values equals 5
			if (list.get(i) + list.get(i + 1) == 5) {
				// Print the pair directly in the simple format
				System.out.println(list.get(i) + " " + list.get(i + 1));
			}
		}
	}

	// @Test

	public void tester() {

		// GapInc gp=new GapInc();

		// gp.def(20);

		String cNo = "1234567891234567";

		String mNo = maskCard(cNo);

		System.out.println(mNo);

	}

	public String maskCard(String maskData) {

		if (maskData.length() < 12) {

			throw new IllegalArgumentException("Must<12");

		}

		String fsix = maskData.substring(0, 6);

		String lsix = maskData.substring(maskData.length() - 6);

		String mNum = fsix + "@@@@" + lsix;

		return mNum;

	}

	// *************REVERSE A LIST***************

	public void dd() {

		List<String> list = Arrays.asList("are", "you", "how");

		int size = list.size();

		for (int i = size - 1; i >= 0; i--) {

			System.out.print(list.get(i));

			System.out.print(" ");

		}

	}

	// *************MAKE AN ARRY BY ADDING 2 ARRAY******************

	public void addArray() {

		int[] a = { 1, 2, 3 };

		int[] a2 = { 4, 5, 6 };

		int size1 = a.length;

		int size2 = a2.length;

		int[] a3 = new int[size1 + size2];

		int index = 0;

		for (int i = 0; i < size1; i++) {

			a3[index] = a[i];

			index++;

		}

		for (int j = 0; j < size2; j++) {

			a3[index] = a2[j];

			index++;

		}

		for (int k = 0; k < a3.length; k++) {

			System.out.println(a3[k]);

		}

	}

	// ****************FIND DUPLICATE FROM AN ARRAY*******************

	public void arr() {

		int[] ar = { 1, 2, 3, 4, 5, 6, 4, 7, 3 };// duplicate from int

		int size = ar.length;

		int count = 0;

		for (int i = 0; i < size; i++) {

			for (int j = i + 1; j < size; j++) {

				if (ar[i] == ar[j]) {

					count++;

					System.out.println("Duplicate number are:" + " " + ar[i]);

				}

			}

		}

		// System.out.println("count:" + " " + count);

	}

	// ********************find duplicate in string***************
	
	public void ar() {

		String name = "asmasa";

		char[] ch = name.toCharArray();

		int size = ch.length;

		int count = 0;

		for (int i = 0; i < size; i++) {

			for (int j = i + 1; j < size; j++) {

				if (ch[i] == ch[j]) {

					count++;

					System.out.println(ch[i]);

				}

			}

		}

		// System.out.println("count:"+" "+count);

	}

	// **********FIND ALIGN NUMBER FROM INT ARRAY************

	// @Test

	public void getAlignnumberFromAnArray() {

		int[] ar = { 2, 3, 2, 4, 2, 5, 6, 5, 7, 9 };

		Set<Integer> set = new HashSet<Integer>();

		for (int num : ar) {

			set.add(num);

		}

		System.out.println(set);

	}

	// ***********************PALINDROME***************

	public void a() {

		String name = "mum";

		String str = "";

		char[] ch = name.toCharArray();

		int size = ch.length;

		for (int i = size - 1; i >= 0; i--) {

			str = str + ch[i];

		}
		if (str.equals(name)) {

			System.out.println("palindrome");

		} else {

			System.out.println("not palindrome");

		}

		// System.out.print(str);

		// System.out.print("");

	}

	// ***************PALINDROME BY STRINBUFFER************

	public void sb() {

		String name = "mum";

		StringBuffer sb = new StringBuffer(name);

		String rev = sb.reverse().toString();

		if (rev.equals(name)) {

			System.out.println("palindrone");

		} else {

			// System.out.println("not palindrome");

		}

	}

	// *******************MAXI-MINI FROM AN INTEGER************

	public void getMiniAndMax() {

		Integer[] a = { 2, 3, 4, 5, 6, 90, 4, 90 };

		List<Integer> list = Arrays.asList(a);

		Collections.sort(list);

		System.out.println("minimum" + list.get(0));

		Collections.reverse(list);

		System.out.println("max" + list.get(0));

	}

	// ***************MAX-MIN****************
	public void maxmin() {
		int[] ar = { 2, 5, 2, 6, 111, 9, 1 };
		int max = ar[0];
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] > max) {// IN MIN ar[i]<max(min)
				max = ar[i];
			}
		}
		System.out.println(max);
	}

	public void max() {

		// ***************MAX-SMAX****************
		int[] a = { 10, 22, 44, 111 };

		int max = a[0];

		int smax = a[0];

		for (int b : a) {

			if (b > max) {

				smax = max;

				max = b;

			} else if (b > smax) {

				smax = b;

			}

		}
		System.out.println("max" + max);

		// System.out.println("smax"+smax);

	}

	// ***********************VOWEL TTEST***********************

	public void vow() {

		String v = "asma";

		int index = 0;

		char[] ch = v.toCharArray();

		int size = ch.length;

		for (int i = 0; i < size; i++) {

			if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {

				index++;

				// System.out.println(ch[i]);

			}

		}

		// System.out.println("index:"+" "+index);

	}

	// *****************VOWEL TEST*********************

	// ****************

	public void vowel() {

		String str = "asme";

		int count = 0;

		int size = str.length();

		for (int i = 0; i < size; i++) {

			if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
					|| str.charAt(i) == 'u') {

				count++;

				System.out.println("vowwwww:" + str.charAt(i));

			}

			// System.out.println(count);

		}

	}

	// ***************************duplicate in array*******************

	public void dupli() {

		int ar[] = { 2, 3, 4, 2, 5, 6, 5, 4, 7, 8 };

		int size = ar.length;

		int index = 0;

		for (int i = 0; i < size; i++) {

			for (int j = i + 1; j < size; j++) {

				if (ar[i] == ar[j]) {

					index++;

					System.out.println(ar[i]);

				}

			}

		}

		// System.out.println("index"+" "+index);

	}

	// **********************SPLIT A STRING***************

	public void add() {

		String name = "asma123";

		// name.split(s);

		// char[]ch=name.toCharArray();

		String[] neo = name.split("m");

		int size = neo.length;

		for (int i = 0; i < size; i++) {

			// System.out.println(neo[i]);

		}

	}

	// ****************** REVERSE STRING WORDWISE ***********************

	// @Test

	public void revStringWord() {

		String sen = "asma has 2 dogs";

		String[] words = sen.split(" ");

		String revString = " ";

		for (String w : words) {

			String revWord = " ";

			int size = w.length();

			for (int i = size - 1; i >= 0; i--) {

				revWord = revWord + w.charAt(i);

			}
			revString = revString + revWord + " ";

			// System.out.println(revString);

		}

	}

	// *************REVERSE WORDWISE *******************

	// @Test

	public void revWord() {

		String str = "Suha has 2 cats";

		String[] words = str.split(" ");

		String revWords = "";

		for (String w : words) {

			StringBuffer sb = new StringBuffer(w);

			sb.reverse();

			revWords = revWords + sb.toString() + " ";

		}

		// System.out.println(revWords);

	}

	// ***************** ODD OR EVEN NUMBER*****************

	// @Test

	public void odd() {

		int n = 20;

		for (int i = 1; i <= n; i++) {

			if (i % 2 != 0) {

				// System.out.println(i);

			}

		}

	}

	// ******************INT REV****************

	public class BankOfA {

		// @Test

		public void reverseString() {

			int num = 123;

			// int reverse=0;

			int sum = 0;

			while (num > 0) {

				int digit = num % 10;

				// reverse=digit+reverse*10;

				sum = sum + digit;

				num = num / 10;
			}

			// System.out.println(reverse);

			// System.out.println("sum:"+" "+sum);

		}

		// ********************STRING ALTER VALUE*************

		public class Bank {

			// @Test

			public void exchangeValue() {

				String a = "asmat";

				String b = "mshamim";

				String[] name = { "asmat", "mshamim" };

				// List<String>list=Arrays.asList(name);

				int size = name.length;

				for (int i = 0; i < size; i++) {

					a = name[1];

					b = name[0];

					// a=list.get(1);

					// b=list.get(0);

				}
				System.out.println("a:" + " " + a);

				// System.out.println("b"+" "+b);

			}

		}

	}

	// *******************SORT AN ARRAY*************

	public void febon() {

		int[] arr = { 2, 4, 1, 5, 7, 9, -1, 8, -2 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int t = arr[i];
					arr[i] = arr[j];
					arr[j] = t;
				}
				for (int k = 0; k < arr.length; k++) {
					System.out.println(arr[k]);
				}
			}

			// Integer[]ar= {2,4,1,5,7,9,-1,8,-2};
			// List<Integer> li=Arrays.asList(ar);
			// Collections.sort(li);

			// System.out.println(Arrays.toString(ar));

		}
	}

	// ********************FACTORIAL NUMBER INT******************

	// public void factorial() {
	//
	// int num=4;
	//
	// int fact=1;
	//
	// for(int i=1;i<=num;i++) {
	//
	// fact=fact*i;
	//
	// }
	//
	// System.out.println(fact);
	//
	// }

	// *******************factorial number by system.inn

	public void rev() {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter your num");

		int num = sc.nextInt();

		// int num;

		for (int i = 2; i <= num; i++) {

			for (int j = 2; j <= num; j++) {

				if (j == i) {

					System.out.println(i);

				} else if (i % j == 0) {

					break;

				}

			}

		}

	}

	// ****************SUM AN ARRAY******************

	public void sumOfArray() {

		int[] ar = { 2, 3, 4, 5, 6 };

		int sum = 0;

		for (int a : ar) {

			sum += a;

		}

		// System.out.println(sum);

	}

	// @Test
	public void ari() {// *************SORT AN ARRAY WITHOUT SORT METHOD

		int[] ar = { 66, 88, 77, 33, 99, 66 };
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar.length; j++) {
				if (ar[i] > ar[j]) {
					int t = ar[i];
					ar[i] = ar[j];
					ar[j] = t;
				}
			}
		}
		for (int k = 0; k < ar.length; k++) {
			System.out.println("sort an array:" + ar[k]);
		}
		// Arrays.sort(ar);

		// System.out.println(Arrays.toString(ar));

		// List list=Arrays.asList(Arrays.toString(ar));

	}
}
