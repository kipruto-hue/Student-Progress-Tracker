/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentTracker;

/**
 *
 * @author DannyDen
 */

    public class TrackProgressForm extends Form {
        private String processId;
        
    public TrackProgressForm(String processId) {
        super("Track Process Form");
        this.processId = processId;
    }
    @Override
    public void submit() {
        System.out.println("Tracking process with ID: " + processId);
     }
  }