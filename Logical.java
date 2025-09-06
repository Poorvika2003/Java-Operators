Logical operator

class Logical
{
	public static void main(String[] arhs)
	{
		int a = 1;
		int b = 2;
		Boolean result = a < b && a == 1;
		system.out.println(result);
		system.out.println(a <= 4 && a == b);

		system.out.println(----------------------);

		system.out.println(a < 5 || b == 5);
		system.out.println(a == b || b != 2);

		system.out.println(----------------------);

		system.out.println(true);
		system.out.println(false);

		system.out.println(----------------------);

		system.out.println(!true);
		system.out.println(!false);

		system.out.println(----------------------);

		system.out.println(!(1 < 2));
		system.out.println(!(20 < 50));
	}
}

