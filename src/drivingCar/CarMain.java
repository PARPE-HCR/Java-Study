package drivingCar;

interface Component{
	void attach();
}

interface Operation{
	void run();
	void stop();
}

interface Engine extends Component,Operation{
}

interface Tire extends Component,Operation{
}

class HyundaiEngine implements Engine{
	private String Name;
	public HyundaiEngine() {
		this.Name = "현대";
	}
	@Override
	public void attach() {
		System.out.println(Name + "엔진을 장착했습니다");
	}
	@Override
	public void run() {
		System.out.println(Name + "엔진이 작동합니다");
	}
	@Override
	public void stop() {
		System.out.println(Name + "엔진이 정지합니다");
	}
}
class KiaEngine implements Engine{
	private String Name;
	public KiaEngine() {
		this.Name = "기아";
	}
	@Override
	public void attach() {
		System.out.println(Name + "엔진을 장착했습니다");
	}
	@Override
	public void run() {
		System.out.println(Name + "엔진이 작동합니다");
	}
	@Override
	public void stop() {
		System.out.println(Name + "엔진이 정지합니다");
	}
}

class HankookTire implements Tire{
	private String Name;
	public HankookTire() {
		this.Name = "한국";
	}
	@Override
	public void attach() {
		System.out.println(Name + "타이어를 장착했습니다");
	}
	@Override
	public void run() {
		System.out.println(Name + "타이어가 회전합니다");
	}
	@Override
	public void stop() {
		System.out.println(Name + "타이어가 정지합니다");
	}
}

class KiaTire implements Tire{
	private String Name;
	public KiaTire() {
		this.Name = "기아";
	}
	@Override
	public void attach() {
		System.out.println(Name + "타이어를 장착했습니다");
	}
	@Override
	public void run() {
		System.out.println(Name + "타이어가 회전합니다");
	}
	@Override
	public void stop() {
		System.out.println(Name + "타이어가 정지합니다");
	}
}
class Car{
	private Engine myengine;
	private Tire mytire;
	public void attachEngine(Engine engine) {
		myengine = engine;
		myengine.attach();
	}
	public void attachTire(Tire tire) {
		mytire = tire;
		mytire.attach();
	}
	public void run() {
		System.out.println("자동차 움직이는 중....");
		myengine.run();
		mytire.run();
		myengine.stop();
		mytire.stop();
	}
}


public class CarMain{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 첫 번째 시나리오
		Car myCar = new Car();
		// 엔진과 타이어를 붙여서 run
		System.out.println("첫 번째 시나리오:");
		Engine myengine = new HyundaiEngine();               
		Tire mytire = new HankookTire();
		myCar.attachEngine(myengine);
		myCar.attachTire(mytire);
		// 자동차 실행
		myCar.run();
		System.out.println();
		// 두 번째 시나리오
		System.out.println("두 번째 시나리오:");
		// 기존 변수를 재활용하여 다른 브랜드의 엔진과 타이어를 붙여서 run
		myengine = new KiaEngine();
		mytire = new HankookTire();
		myCar.attachEngine(myengine);
		myCar.attachTire(mytire);
		// 자동차 실행
		myCar.run();
	}
}
