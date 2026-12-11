package aws.cryptography.dbesdk.testserver.server.handler;

import aws.cryptography.dbesdk.testserver.server.error.OperationWrapper;
import aws.cryptography.dbesdk.testserver.server.model.GetNumberOfQueriesInput;
import aws.cryptography.dbesdk.testserver.server.model.GetNumberOfQueriesOutput;
import aws.cryptography.dbesdk.testserver.server.service.GetNumberOfQueriesOperation;
import software.amazon.smithy.java.server.RequestContext;

/**
 * This server does not implement GetNumberOfQueries yet. It must still
 * register a handler because the generated service builder requires every
 * modeled operation, so this stub reports the operation unsupported. Tests gate
 * on {@code beacon-partitions}, which java-v3-server declares unsupported, so
 * this stub is never exercised in the matrix.
 */
public final class GetNumberOfQueriesHandler
  implements GetNumberOfQueriesOperation {

  private final OperationWrapper wrapper;

  public GetNumberOfQueriesHandler(OperationWrapper wrapper) {
    this.wrapper = wrapper;
  }

  @Override
  public GetNumberOfQueriesOutput getNumberOfQueries(
    GetNumberOfQueriesInput input,
    RequestContext context
  ) {
    return wrapper.invoke(
      "GetNumberOfQueries",
      () -> {
        throw new UnsupportedOperationException(
          "GetNumberOfQueries is not implemented by the Java test server"
        );
      }
    );
  }
}
