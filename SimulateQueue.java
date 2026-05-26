package queue;

public class SimulateQueue {

	CustomerInfo[][] allEvents; //events in each and every queue
 
	MyQueue[] allQueues; // queues of people, corresponding to the events

	public SimulateQueue(CustomerInfo[][] allEvents, MyQueue[] allQueues) {
		super();
		this.allEvents = allEvents;
		this.allQueues = allQueues;
	}

	/**
	 * Updates the states of all the queues to the ones at time just before t (not including t).
	 * Assumes queues are at their starting states (or empties them first).
	 * * @param t The time threshold; only events with time < t are processed.
	 * @throws Exception Thrown if a queue operation fails (e.g., trying to removeFirst from an empty queue).
	 */
	public void stateBeforeTimeT(int t) throws Exception {
		// Step 1: Reset all queues to ensure we are starting from the beginning.
		// Since MyQueue has no makeEmpty(), we must loop and remove all elements.
		if (allQueues != null) {
			for (int i = 0; i < allQueues.length; i++) {
				MyQueue currentQueue = allQueues[i];
				if (currentQueue != null) {
					// Sub-Step 1.1: Loop and remove data until the queue is empty.
					while (!currentQueue.isEmpty()) {
						// We don't care about the returned value, only that the queue is emptied.
						currentQueue.removeFirst(); 
					}
				}
			}
		}
		// Reasoning for Step 1: The requirement states the method "always updates queues from the starting time."
		// Manually emptying each queue ensures it is at the required "starting state" (empty) before simulation begins.

		// Step 2: Iterate through each individual queue's event array.
		if (allEvents != null) {
			// i is the index of the current queue we are processing
			for (int i = 0; i < allEvents.length; i++) {
				
				CustomerInfo[] eventsForQueue = allEvents[i];
				MyQueue currentQueue = allQueues[i];
				
				// Step 3: Check if both the events array and the queue object exist for the current index
				if (eventsForQueue != null && currentQueue != null) {
				
					// Step 4: Iterate through all events for the current queue.
					// j is the index of the event in the current queue's event array.
					for (int j = 0; j < eventsForQueue.length; j++) {
						
						CustomerInfo event = eventsForQueue[j];
						
						// Step 5: Apply time constraint: only process if event time is STRICTLY less than t.
						// The method getTime() is used as per the CustomerInfo class definition.
						if (event.getTime() < t) {
							
							// Step 6: Process event based on eventType (1: joins, -1: leaves).
							// The method getEvent() is used as per the CustomerInfo class definition.
							if (event.getEvent() == 1) {
								// Enqueue: A person joins the queue (represented by integer 1, inserted at the back).
								// insertLast() is the correct method from the MyQueue interface.
								currentQueue.insertLast(1); 
							} else if (event.getEvent() == -1) {
								// Dequeue: A person finishes paying and leaves the queue (removed from the front).
								// removeFirst() is the correct method from the MyQueue interface.
								currentQueue.removeFirst(); 
							}
							// Events with other eventType values are ignored.
						} else {
							// Step 7: Optimization: Since event times in the array are sorted (small to large),
							// we can stop processing events for this queue once we hit time >= t.
							break;
						}
					}
				}
			}
		}
	}

}
