# 1) Build app image
docker compose build

# 2) Khởi động toàn bộ stack
docker compose --profile with-app up -d

# 3) Truy cập
# App:        http://localhost:8080
# MySQL:      localhost:3306  (user: appuser / apppass)
# MongoDB:    mongodb://localhost:27017
# Elasticsearch API: http://localhost:9200
# Kibana:     http://localhost:5601
# Grafana:    http://localhost:3000  (admin/admin lần đầu)

docker compose --profile with-app up -d

docker compose up -d
