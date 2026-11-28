### Running the project
Need to run 3 processes:
- `BusCommands` is the software bus router. After running it, enter `start 7150` into the shell to start
the router on port 7150. Both the Elevator Controller and Motion Mechanics repos assume the bus is on port 7150.
  - TODO: change Manager's main method to accept port as an arg.
- `Manager` is the main ElevatorController entry point. Needs to be started **after** the bus router.
- `ManualControlCenter` or `MockControlCenter`: testing/development mocks. 
  - `ManualControlCenter` accepts Service and GoTo commands from STDIN.
  - `MockControlCenter` issues random Service and GoTo commands.