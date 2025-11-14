package talloyota;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Toyotas {

	public static void main(String[] args) {
		
		Integer[]ar= {1,2,3,4,5,6,100};
		
		List<Integer>li=new ArrayList<Integer>();
		for(Integer in:ar) {
			li.add(in);}
			Collections.sort(li);
			System.out.println(li.get(0));
		Collections.reverse(li);
          System.out.println(li.get(0));
	}

}
