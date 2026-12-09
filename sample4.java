class checkYear{

public String isLeap(int n){


 if (n%4==0){

	return n + "is leap"


}

else{
		return n + "is not leap"

}


		}


	}

	
}

class sample1{

	public static void main(String [] args){
		
		checkYear obj = new checkYear();
		String result= obj.isLeap(2016);
		System.out.println(result);





	}




}