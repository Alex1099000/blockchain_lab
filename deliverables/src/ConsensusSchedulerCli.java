import services.SenderService;
import services.SendingConfirmationService;
import services.SendingConfirmationServiceImpl;

public class ConsensusSchedulerCli {

    public static void main(String[] args) {
        SendingConfirmationService confirmationService = new SendingConfirmationServiceImpl();

        boolean consensusReached = confirmationService.sendForConfirmationCustomId(
                new SimpleSenderService(),
                "prog-autom-consensus-analyzer/results/task3-four-org-backwards/results.json",
                863288480
        );

        System.out.println("Consensus reached: " + consensusReached);
    }

    static class SimpleSenderService implements SenderService {
        @Override
        public int getReply(String orgName, int transactionId) {
            double probability = 0.0;

            if (orgName.equals("Org1")) {
                probability = 0.92;
            } else if (orgName.equals("Org2")) {
                probability = 0.90;
            } else if (orgName.equals("Org3")) {
                probability = 0.89;
            } else if (orgName.equals("Org4")) {
                probability = 0.87;
            }

            if (Math.random() < probability) {
                return 1;
            }

            return 0;
        }

        @Override
        public int getMaxRequestNum() {
            return 20;
        }

        @Override
        public int getMaxRequestTotalNum() {
            return 200;
        }

        @Override
        public long getTimeoutSec() {
            return 0;
        }

        @Override
        public long getWaitingTimeSec() {
            return 0;
        }

        @Override
        public String getLogPath() {
            return "deliverables/task3-scheduler.log";
        }
    }
}
