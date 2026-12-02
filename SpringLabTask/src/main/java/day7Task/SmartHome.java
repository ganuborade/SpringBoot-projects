package day7Task;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import lombok.Data;
@Data
public class SmartHome {

	private List<String> devices;
	private Vector<String> supportedModels;
	private Set<String> rooms;
	private Map<String,String> deviceLocations;
	
	
	public SmartHome() {
		super();
	}
	public List<String> getDevices() {
		return devices;
	}
	public void setDevices(List<String> devices) {
		this.devices = devices;
	}
	public Vector<String> getSupportedModels() {
		return supportedModels;
	}
	public void setSupportedModels(Vector<String> supportedModels) {
		this.supportedModels = supportedModels;
	}
	public Set<String> getRooms() {
		return rooms;
	}
	public void setRooms(Set<String> rooms) {
		this.rooms = rooms;
	}
	public Map<String, String> getDeviceLocations() {
		return deviceLocations;
	}
	public void setDeviceLocations(Map<String, String> deviceLocations) {
		this.deviceLocations = deviceLocations;
	}
	@Override
	public String toString() {
		return "SmartHome [devices=" + devices + ", supportedModels=" + supportedModels + ", rooms=" + rooms
				+ ", deviceLocations=" + deviceLocations + "]";
	}
	
	
}
