// Note: Requires aws-java-sdk-s3
/*
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import java.io.File;

public class S3Service {
    private final AmazonS3 s3Client;

    public S3Service(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }

    public void uploadFile(String bucket, String key, String filePath) {
        s3Client.putObject(new PutObjectRequest(bucket, key, new File(filePath)));
        System.out.println("Uploaded successful!");
    }
}
*/
