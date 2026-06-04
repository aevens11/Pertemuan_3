import java.util.*;

public class Mahasiswa {
    public static void main(String[] args){
        List<String> datalist= new ArrayList<>();
        datalist.add("hasan bot");
        datalist.add("hasan bot pro max");
        datalist.add("hasan kecepirit");

        datalist.remove("hasan bot");

        System.out.println("Data List" + datalist );

        //set
        Set<String> dataset= new HashSet<>();
        dataset.add("bebek hasan");
        dataset.add("ayam hasan");
        dataset.add("maklor hasan");
        dataset.add("pempek hasan");

        dataset.remove("hasan bebek");

        System.out.println("Data Set:" + dataset);

        Set<String> dataset2= new HashSet<>();
        dataset2.add("esteh kasan");
        dataset2.add("cilor lasan");
        dataset2.add("komix tasan");
        dataset2.add("doritos sasan");

        dataset2.remove("esteh kasan");

        System.out.println("Data Set:" + dataset2);

        Set<String> dataset3 = new TreeSet<>();
        dataset3.add("tatapan");
        dataset3.add("sapaan");
        dataset3.add("perilaku");
        dataset3.add("gerakan");

        dataset3.remove("tatapan");

        System.out.println("Data Set:" + dataset3);

        Map<String,Integer> stokBuah = new HashMap<>();
        stokBuah.put("Apel",50);
        stokBuah.put("Mangga",150);

        stokBuah.remove("Apel");

        System.out.println("Stok Apel" + stokBuah.get("Apel"));
        System.out.println("Stok Mangga" + stokBuah.get("Mangga"));
    }
}
