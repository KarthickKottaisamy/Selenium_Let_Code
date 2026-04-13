package functions;

public class Methods2 {

	public static void main(String[] args) {
		// Methods with Parameter
		// Method Over Loading or Compile-Time Polymorphism
		Methods2 video = new Methods2();
		video.deleteVideo("Basic Functionality");
		video.deleteVideo(002);

	}

	private void deleteVideo(String videoName) {
		System.out.println("Deleted Video - " + videoName);
	}

	private void deleteVideo(int videoNumber) {
		System.out.println("Deleted Video - " + videoNumber);
	}
}
