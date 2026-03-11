package Utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class EnvironmentManager {

	private Properties envProperties;
	private String activeEnv;

	public EnvironmentManager() {
		try {
			envProperties = new Properties();
			FileInputStream fis = new FileInputStream("./src/test/resources/environment.properties");
			envProperties.load(fis);
			activeEnv = envProperties.getProperty("active.env", "qa");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getURL() {
		return envProperties.getProperty(activeEnv + ".url");
	}

	public String getEmail() {
		return envProperties.getProperty(activeEnv + ".email");
	}

	public String getPassword() {
		return envProperties.getProperty(activeEnv + ".password");
	}

	public String getActiveEnvironment() {
		return activeEnv;
	}

	public void setActiveEnvironment(String env) {
		this.activeEnv = env;
	}
}
