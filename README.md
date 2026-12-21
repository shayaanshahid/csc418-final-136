# csc418-final-136

ShopCalc for FA23-BSE-136: a small Java service with CI, CD and monitoring on one EC2 instance.

- App port: 8136
- Formula: `score(x) = x * 3 + 6`
- HighCPU threshold: 60%
- Scrape interval: 15s
- Image and container: `shopcalc-136`

## Run locally

    mvn package
    docker build -t shopcalc-136:dev .
    docker run --rm -e REG_NO=FA23-BSE-136 -p 8136:8080 shopcalc-136:dev
    curl "localhost:8136/score?x=5"    # 21

## Monitoring

    ansible-playbook ansible/playbook.yml
