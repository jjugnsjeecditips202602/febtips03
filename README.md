# CDI勉強会 TIPS03 bean-discovery-mode="none"でBean検知を無効化

## セットアップ

1. git cloneする。

```
git clone https://github.com/jjugnsjeecditips202602/febtips03.git
```

2. ビルドする

```
cd febtips03
mvn clean package
```

targetフォルダ直下に「febtips03-0.0.1-SNAPSHOT.war」が作成されていることを確認

3. WildFlyまたはJBoss EAPにwarをデプロイ

jboss-cliまたは管理コンソールでwarをデプロイする。

jboss-cliでデプロイする際のコマンド例

```
deploy C:\dev\febtips03\target\febtips03-0.0.1-SNAPSHOT.war --force
```

APサーバーの標準出力に次のような文言が表示されることを確認

```
18:07:53,284 INFO  [org.jboss.as.repository] (management-handler-thread - 6) WFLYDR0001: ロケーション C:\opt\jboss\eap800\standalone\data\content\73\f0b67fc5ca1ef0b3a0748669d8736f24d82a04\content にコンテンツが追加されました。
18:07:53,299 INFO  [org.jboss.as.server.deployment] (MSC service thread 1-8) WFLYSRV0027: "febtips03-0.0.1-SNAPSHOT.war" (runtime-name: "febtips03-0.0.1-SNAPSHOT.war") のデプロイメントを開始しました。
18:07:54,536 WARN  [org.jboss.weld.deployer] (MSC service thread 1-6) WFLYWELD0013: デプロイメント febtips03-0.0.1-SNAPSHOT.war には Jakarta Contexts and Dependency Injection アノテーションが含まれますが、Bean アーカイブは見つかりませんでした (beans.xml および Beanを定義するアノテーションを持つクラスがありません)。
18:07:54,731 INFO  [org.jboss.resteasy.resteasy_jaxrs.i18n] (ServerService Thread Pool -- 129) RESTEASY002225: Deploying jakarta.ws.rs.core.Application: class io.github.futokiyo.febtips03.rest.JakartaRESTActivator
18:07:54,758 INFO  [org.wildfly.extension.undertow] (ServerService Thread Pool -- 129) WFLYUT0021: 登録された web コンテキスト: '/febtips03-0.0.1-SNAPSHOT' (サーバー 'default-server' 用)
18:07:54,996 INFO  [org.jboss.as.server] (management-handler-thread - 6) WFLYSRV0010: "febtips03-0.0.1-SNAPSHOT.war" (runtime-name : "febtips03-0.0.1-SNAPSHOT.war") をデプロイしました。
```


## 動作確認

ブラウザのURLに、
```
http://localhost:8080/febtips03-0.0.1-SNAPSHOT/rest3/learn
```
と打ち込み、「Cannot invoke "io.github.futokiyo.febtips03.service.TodoService.doLearn()" because "this.todoService" is null」が表示され、コンソールのログに、#study start.は表示されるが、NullPointerExceptionが発生していることを確認。






