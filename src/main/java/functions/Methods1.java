package functions;

public class Methods1 {

	public static void main(String[] args) {
		Methodologies method = new Methodologies();
		method.createVideo();
		method.videoUpload();
		if (method.videoUploaded()) {
			System.out.println("Uploaded");
		} else {
			System.out.println("Failed");
		}
		String SM = method.videoShared();
		System.out.println(SM);
	}
}

//Creating a Method
class Methodologies {
	public void createVideo() {
		System.out.println("Video Created");
	}

	public void videoUpload() {
		System.out.println("Uploading....");
	}

	public boolean videoUploaded() {
		return true;
	}

	public String videoShared() {
		return "Instagram";
	}
}
