package a_Introductory;


import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import a_Introductory.Point;


public class PointTest {
	private List<Point>pointList=new ArrayList<Point>();
	
	@Before
	public void setUp() throws Exception {
//		p1 = new Point(7, 9);
//		p2 = new Point(-3, -30);
//		p3 = new Point(-10, 3);
		readFile();
	}
	public void readFile() throws IOException {
		BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\My Hoi\\eclipse-workspace\\junit\\test\\data\\Point.csv"));
		String line;
		br.readLine();
		while((line=br.readLine())!=null) {
			String[]data=line.split(",");
			int x=Integer.parseInt(data[0]);
			int y=Integer.parseInt(data[1]);
			int a=Integer.parseInt(data[2]);
			int b=Integer.parseInt(data[3]);
			pointList.add(new Point(x,y));
			pointList.add(new Point(a,b));
		}
		br.close();
	}
	@Test
	public void testAdd() {
		
		for(int i=0;i<pointList.size()-1;i++) {
			Point p1=pointList.get(i);
			Point p2=pointList.get(i+1);
			Point res=p1.add(p2);
			assertEquals((int)p1.x+p2.x,(int) res.x);
			assertEquals((int)p1.y+p2.y,(int) res.y);
		}
//		Point res1 = p1.add(p2);
//		Point res2 = p1.add(p3);
		
//		assertEquals("0",4,res1.x);
//		assertEquals(-21, res1.y);
//		assertEquals(-3, res2.x);
//		assertEquals(12, res2.x);
	}
	@Test
	public void testSub() {
		for (int i = 0; i < pointList.size() - 1; i++) {
	        Point p1 = pointList.get(i);
	        Point p2 = pointList.get(i + 1);

	        Point res = p1.sub(p2);

	        assertEquals((int)p1.x-p2.x,(int) res.x);
			assertEquals((int)p1.y-p2.y,(int) res.y);
	    }
//		Point res1 = p1.sub(p2);
//		Point res2 = p1.sub(p3);
		
//		assertEquals(4, res1.x);
//		assertEquals(-21, res1.y);
//		assertEquals(-3, res2.x);
//		assertEquals(12, res2.x);
	}

}
