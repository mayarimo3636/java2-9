
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState cat = new Exp9_CatState();
		
		cat.syurui = "茶トラ";
		cat.nennrei = 6;
		cat.taijyuu = 4.2;
		cat.ketuekigata = 'b';
		cat.kettosyo = false;
		
		System.out.println("種類:"+cat.syurui +"年齢:"+cat.nennrei +"体重:"+cat.taijyuu +"血液型:"+cat.ketuekigata +"血統書:"+cat.kettosyo);
		
		
        Exp9_DogState dog = new Exp9_DogState();
		
		dog.syurui = "柴犬";
		dog.nennrei = 8;
		dog.taijyuu = 8.3;
		dog.ketuekigata = 'a';
		dog.kettosyo = false;
		
		System.out.println("種類:"+dog.syurui +"年齢:"+dog.nennrei +"体重:"+dog.taijyuu +"血液型:"+dog.ketuekigata +"血統書:"+dog.kettosyo);
		
		
		
				
		
		

	}

}
